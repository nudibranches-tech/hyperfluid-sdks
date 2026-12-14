# this file is @generated
# ruff: noqa: I001  (where the package sorts depends on whether it is generated yet)
import unittest
from uuid import UUID

from hyperfluid.models import DraftQuestionRequest, DraftRequest

from perseid_mock import call, decode, mock


class YggdrasilAssistTest(unittest.TestCase):
    def test_create_answer(self) -> None:
        client, requests = mock(200, "application/json", '{"answer":"sample"}')
        call(
            client.yggdrasil.assist.create_answer,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            body=decode(
                DraftQuestionRequest, '{"question":"sample","sentence":"sample"}'
            ),
        )
        self.assertEqual(
            requests,
            [
                "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/assist/answers"
            ],
        )

    def test_create_draft(self) -> None:
        client, requests = mock(
            200,
            "text/event-stream",
            'data: {"type":"capability","purpose":"sample","slug":"sample","title":"sample"}\n\n',
        )
        for _ in call(
            client.yggdrasil.assist.create_draft,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            body=decode(DraftRequest, '{"sentence":"sample"}'),
        ):
            pass
        self.assertEqual(
            requests,
            [
                "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/assist/drafts"
            ],
        )
