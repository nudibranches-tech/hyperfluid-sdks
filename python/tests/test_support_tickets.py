# this file is @generated
# ruff: noqa: I001  (where the package sorts depends on whether it is generated yet)
import unittest
from uuid import UUID

from hyperfluid.models import CreateSupportTicketRequest, UpdateTicketStatusRequest

from perseid_mock import call, decode, mock


class SupportTicketsTest(unittest.TestCase):
    def test_list(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '[{"category":"billing","created_at":"2024-03-15T10:30:45.123+02:00","created_by_display":"sample","id":"00000000-0000-0000-0000-000000000000","last_activity_at":"2024-03-15T10:30:45.123+02:00","organization_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","priority":"normal","reference":"sample","status":"pending_customer","subject":"sample","updated_at":"2024-03-15T10:30:45.123+02:00"}]',
        )
        call(client.support.tickets.list, UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"))
        self.assertEqual(
            requests,
            [
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/support/tickets"
            ],
        )

    def test_create(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"category":"billing","created_at":"2024-03-15T10:30:45.123+02:00","created_by_display":"sample","id":"00000000-0000-0000-0000-000000000000","last_activity_at":"2024-03-15T10:30:45.123+02:00","organization_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","priority":"normal","reference":"sample","status":"pending_customer","subject":"sample","updated_at":"2024-03-15T10:30:45.123+02:00"}',
        )
        call(
            client.support.tickets.create,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            body=decode(
                CreateSupportTicketRequest,
                '{"body_markdown":"sample","subject":"sample"}',
            ),
        )
        self.assertEqual(
            requests,
            [
                "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/support/tickets"
            ],
        )

    def test_retrieve(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"category":"billing","created_at":"2024-03-15T10:30:45.123+02:00","created_by_display":"sample","id":"00000000-0000-0000-0000-000000000000","last_activity_at":"2024-03-15T10:30:45.123+02:00","organization_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","priority":"normal","reference":"sample","status":"pending_customer","subject":"sample","updated_at":"2024-03-15T10:30:45.123+02:00"}',
        )
        call(
            client.support.tickets.retrieve,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/support/tickets/3fa85f64-5717-4562-b3fc-2c963f66afa6"
            ],
        )

    def test_list_events(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '[{"actor_display":"sample","actor_kind":"org_user","created_at":"2023-12-31T23:59:59.999-05:30","id":"00000000-0000-0000-0000-000000000000","kind":"sample"}]',
        )
        call(
            client.support.tickets.list_events,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/support/tickets/3fa85f64-5717-4562-b3fc-2c963f66afa6/events"
            ],
        )

    def test_status(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"category":"billing","created_at":"2024-03-15T10:30:45.123+02:00","created_by_display":"sample","id":"00000000-0000-0000-0000-000000000000","last_activity_at":"2024-03-15T10:30:45.123+02:00","organization_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","priority":"normal","reference":"sample","status":"pending_customer","subject":"sample","updated_at":"2024-03-15T10:30:45.123+02:00"}',
        )
        call(
            client.support.tickets.status,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            body=decode(UpdateTicketStatusRequest, '{"status":"open"}'),
        )
        self.assertEqual(
            requests,
            [
                "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/support/tickets/3fa85f64-5717-4562-b3fc-2c963f66afa6/status"
            ],
        )
