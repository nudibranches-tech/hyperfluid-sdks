# this file is @generated
# ruff: noqa: I001  (where the package sorts depends on whether it is generated yet)
import unittest
from uuid import UUID

from hyperfluid.models import (
    SetKafkaSchemaCompatibilityRequest,
    CheckKafkaSchemaCompatibilityRequest,
    RegisterKafkaSchemaRequest,
)

from perseid_mock import call, decode, mock


class KafkaSchemasSchemasSubjectsTest(unittest.TestCase):
    def test_list(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"subjects":[{"compatibility":"FULL","latest_version":-2147483648,"schema_type":"json","subject":"sample"}]}',
        )
        call(
            client.kafka_schemas.schemas.subjects.list,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "GET /api/v1/kafka-services/3fa85f64-5717-4562-b3fc-2c963f66afa6/schemas/subjects"
            ],
        )

    def test_update_compatibility(self) -> None:
        client, requests = mock(
            200, "application/json", '{"level":"FORWARD","subject":"sample"}'
        )
        call(
            client.kafka_schemas.schemas.subjects.update_compatibility,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            "subject",
            body=decode(SetKafkaSchemaCompatibilityRequest, '{"level":"FORWARD"}'),
        )
        self.assertEqual(
            requests,
            [
                "PUT /api/v1/kafka-services/3fa85f64-5717-4562-b3fc-2c963f66afa6/schemas/subjects/subject/compatibility"
            ],
        )

    def test_check_kafka_compatibility(self) -> None:
        client, requests = mock(
            200, "application/json", '{"is_compatible":false,"messages":["sample"]}'
        )
        call(
            client.kafka_schemas.schemas.subjects.check_kafka_compatibility,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            "subject",
            body=decode(
                CheckKafkaSchemaCompatibilityRequest,
                '{"schema":"sample","schema_type":"protobuf"}',
            ),
        )
        self.assertEqual(
            requests,
            [
                "POST /api/v1/kafka-services/3fa85f64-5717-4562-b3fc-2c963f66afa6/schemas/subjects/subject/compatibility-check"
            ],
        )

    def test_list_versions(self) -> None:
        client, requests = mock(200, "application/json", '{"versions":[-2147483648]}')
        call(
            client.kafka_schemas.schemas.subjects.list_versions,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            "subject",
        )
        self.assertEqual(
            requests,
            [
                "GET /api/v1/kafka-services/3fa85f64-5717-4562-b3fc-2c963f66afa6/schemas/subjects/subject/versions"
            ],
        )

    def test_create_version(self) -> None:
        client, requests = mock(200, "application/json", '{"id":-2147483648}')
        call(
            client.kafka_schemas.schemas.subjects.create_version,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            "subject",
            body=decode(
                RegisterKafkaSchemaRequest,
                '{"schema":"sample","schema_type":"protobuf"}',
            ),
        )
        self.assertEqual(
            requests,
            [
                "POST /api/v1/kafka-services/3fa85f64-5717-4562-b3fc-2c963f66afa6/schemas/subjects/subject/versions"
            ],
        )

    def test_retrieve_version(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"id":-2147483648,"references":[{"name":"sample","subject":"sample","version":-123456789}],"schema":"sample","schema_type":"protobuf","subject":"sample","version":2147483647}',
        )
        call(
            client.kafka_schemas.schemas.subjects.retrieve_version,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            "subject",
            "version",
        )
        self.assertEqual(
            requests,
            [
                "GET /api/v1/kafka-services/3fa85f64-5717-4562-b3fc-2c963f66afa6/schemas/subjects/subject/versions/version"
            ],
        )
