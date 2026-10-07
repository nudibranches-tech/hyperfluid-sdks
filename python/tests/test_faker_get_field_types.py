# this file is @generated
# ruff: noqa: I001  (where the package sorts depends on whether it is generated yet)
import unittest

from perseid_mock import call, mock


class FakerGetFieldTypesTest(unittest.TestCase):
    def test_list_data_containers_faker_field_types(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"data":[{"category":"sample","description":"sample","field_type":"sample","name":"sample"}],"templates":[{"fields":[{"field_type":"sample","name":"sample","type_name":"sample"}],"name":"sample"}]}',
        )
        call(client.faker_get_field_types.list_data_containers_faker_field_types)
        self.assertEqual(requests, ["GET /api/v1/data-containers/faker/field-types"])
