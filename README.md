# Kafka в BigData

---

### Описание структуры
`AppConsumer` - консьюмер, сообщения выводит в топик
- `resource/application.yml` - настройка сервиса
- `resource/truststore.jks` - хранилище сертификатов
- `consumers/ConsumerNifi.java` - реализация консьюмера

`AppProducer` - продьюсер, генерирует сообщения и отправляет в топик
- `resource/application.yml` - настройка сервиса
- `resource/truststore.jks` - хранилище сертификатов
- `producers/ProducerNifi.java` - реализация продьюсера

`cluster` - информация о создании кластера и вспомогательные файлы
`nifi_cert` - директория с сертификатом для Apache NiFi
`nifi_data` - директория для данных Apache NiFi
`nifi_screenshots` - директория со скриншотами работы и настройки Apache NiFi

## Задача 1
### Описание задачи
Развернуть Kafka-кластер в Yandex Cloud и выполнить его базовую настройку для продакшн-среды.

---

## Шаг 1. Разворачивание кластера

- Выбрал минимальные параметры для кластера (s3-c2-m8), так как для учебы требуется передача минимального набора данных
- Включил Реестр схем данных
- Включил Kafka Rest API
- Включил Kafka UI

![create_cluster](cluster/create_cluster1.png)

- Включил Публичный доступ
![create_cluster](cluster/create_cluster2.png)
- Создал кластер
- ![create_cluster](cluster/info_cluster.png)

## Шаг 2. Настроить хранение данных

- Создал топик в соответсвии с заданием

![create_topic](cluster/create_topic.png)
- Вывел результат с помощью kcat

![info_topic](cluster/info_topic.png)
- создал пользователя `user-kafka` с необходимыми ролями

![create_user](cluster/create_user.png)

## Шаг 3. Настроить Schema Registry

- Создал и сохранил схему в `cluster/schema.json`
- Зарегистрировал схему командой

![create_schema](cluster/create_schema.png)
- Вывел зарегистрированные схемы и версию

![info_schema](cluster/version_topic.png)

## Шаг 4. Проверить работу Kafka:

- Запуск продюсера

![producer](cluster/Producer.png)

- Запуск консьюмера

![consumer](cluster/Consumer.png)

- Проверка в Kafka UI
![ui](cluster/Ui.png)

---

## Задача 2.  Интеграция Kafka с внешними системами (Apache NiFi / Hadoop)
### Описание задачи
Выберите один инструмент для обработки и передачи данных и интегрируйте его с развёрнутым в задании 1 Kafka-кластером.
Инструменты на выбор: Apache NiFi или Apache Hadoop.

## Запуск сервиса
- Если поднят кластер в облаке то в блоке `consumer_app` файла `nifi.yml` переопределить `BOOTSTRAP_SERVERS` 
на адреса своих нод Kafka и запустить `docker-compose -f nifi.yml up -d`. Поднимется Apache NiFi и ConsumerApp.
- Если кластера нет, то выполнить `docker-compose up -d`. Поднимется Kafka, Apache NiFi и ConsumerApp.
P.S Тесты проводились с кластером в облаке, настроенный в рамках первой задачи.

### шаг 1. Настроить Apache Nifi
- Создаём pipeline
![pipeline](nifi_screenshots/pipeline.png)
- Настраиваем `GetFile`
![gtfile](nifi_screenshots/config_getfile.png)
- Настраиваем `KafkaPublisher`
![pipeline](nifi_screenshots/config_publisher.png)
- Настраиваем Controllers для чтения CSV файла, конвертации в json и передачи в облачную кафку, используя 
SASL_SSL
![controllers](nifi_screenshots/controllers.png)
- Кладём файл `input.csv` в `nifi_data` и запускаем процесс
![result](nifi_screenshots/result.png)
- Проверяем лог консьюмера
![consumer](nifi_screenshots/consumer.png)