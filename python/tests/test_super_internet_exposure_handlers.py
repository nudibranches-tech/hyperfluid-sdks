# this file is @generated
# ruff: noqa: I001  (where the package sorts depends on whether it is generated yet)
import unittest
from uuid import UUID

from hyperfluid.models import UpdateDataDockInternetExposureRequestBody

from perseid_mock import call, decode, mock


class SuperInternetExposureHandlersTest(unittest.TestCase):
    def test_retrieve_data_dock_internet_exposure(self) -> None:
        client, requests = mock(
            200, "application/json", '{"desired_exposed":false,"state":"exposed"}'
        )
        call(
            client.super_internet_exposure_handlers.retrieve_data_dock_internet_exposure,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "GET /api/v1/data-docks/3fa85f64-5717-4562-b3fc-2c963f66afa6/internet-exposure"
            ],
        )

    def test_update_data_dock_internet_exposure(self) -> None:
        client, requests = mock(204, None, "")
        call(
            client.super_internet_exposure_handlers.update_data_dock_internet_exposure,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            body=decode(
                UpdateDataDockInternetExposureRequestBody,
                '{"expose_to_internet":false}',
            ),
        )
        self.assertEqual(
            requests,
            [
                "PUT /api/v1/data-docks/3fa85f64-5717-4562-b3fc-2c963f66afa6/internet-exposure"
            ],
        )
