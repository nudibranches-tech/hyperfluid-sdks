# this file is @generated
# ruff: noqa: I001  (where the package sorts depends on whether it is generated yet)
import unittest
from uuid import UUID

from hyperfluid.models import (
    CreateSupportTicketRequest,
    CreateSupportMessageRequest,
    UpdateTicketStatusRequest,
)

from perseid_mock import call, decode, mock


class SupportTest(unittest.TestCase):
    def test_list_tickets(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '[{"category":"billing","created_at":"2024-03-15T10:30:45.123+02:00","created_by_display":"sample","id":"00000000-0000-0000-0000-000000000000","last_activity_at":"2024-03-15T10:30:45.123+02:00","organization_id":"00000000-0000-0000-0000-000000000000","priority":"high","reference":"sample","status":"pending_support","subject":"sample","updated_at":"2023-12-31T23:59:59.999-05:30"}]',
        )
        call(client.support.list_tickets, UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"))
        self.assertEqual(
            requests,
            [
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/support/tickets"
            ],
        )

    def test_create_ticket(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"category":"billing","created_at":"2024-03-15T10:30:45.123+02:00","created_by_display":"sample","id":"00000000-0000-0000-0000-000000000000","last_activity_at":"2024-03-15T10:30:45.123+02:00","organization_id":"00000000-0000-0000-0000-000000000000","priority":"high","reference":"sample","status":"pending_support","subject":"sample","updated_at":"2023-12-31T23:59:59.999-05:30"}',
        )
        call(
            client.support.create_ticket,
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

    def test_retrieve_ticket(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"category":"billing","created_at":"2024-03-15T10:30:45.123+02:00","created_by_display":"sample","id":"00000000-0000-0000-0000-000000000000","last_activity_at":"2024-03-15T10:30:45.123+02:00","organization_id":"00000000-0000-0000-0000-000000000000","priority":"high","reference":"sample","status":"pending_support","subject":"sample","updated_at":"2023-12-31T23:59:59.999-05:30"}',
        )
        call(
            client.support.retrieve_ticket,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/support/tickets/3fa85f64-5717-4562-b3fc-2c963f66afa6"
            ],
        )

    def test_list_ticket_events(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '[{"actor_display":"sample","actor_kind":"org_user","created_at":"2023-12-31T23:59:59.999-05:30","id":"00000000-0000-0000-0000-000000000000","kind":"sample"}]',
        )
        call(
            client.support.list_ticket_events,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/support/tickets/3fa85f64-5717-4562-b3fc-2c963f66afa6/events"
            ],
        )

    def test_list_ticket_messages(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '[{"author_display":"sample","author_kind":"org_user","body_markdown":"sample","created_at":"2024-03-15T10:30:45.123+02:00","id":"00000000-0000-0000-0000-000000000000","ticket_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6"}]',
        )
        call(
            client.support.list_ticket_messages,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/support/tickets/3fa85f64-5717-4562-b3fc-2c963f66afa6/messages"
            ],
        )

    def test_create_ticket_message(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"author_display":"sample","author_kind":"org_user","body_markdown":"sample","created_at":"2024-03-15T10:30:45.123+02:00","id":"00000000-0000-0000-0000-000000000000","ticket_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6"}',
        )
        call(
            client.support.create_ticket_message,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            body=decode(CreateSupportMessageRequest, '{"body_markdown":"sample"}'),
        )
        self.assertEqual(
            requests,
            [
                "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/support/tickets/3fa85f64-5717-4562-b3fc-2c963f66afa6/messages"
            ],
        )

    def test_status_ticket(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"category":"billing","created_at":"2024-03-15T10:30:45.123+02:00","created_by_display":"sample","id":"00000000-0000-0000-0000-000000000000","last_activity_at":"2024-03-15T10:30:45.123+02:00","organization_id":"00000000-0000-0000-0000-000000000000","priority":"high","reference":"sample","status":"pending_support","subject":"sample","updated_at":"2023-12-31T23:59:59.999-05:30"}',
        )
        call(
            client.support.status_ticket,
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
