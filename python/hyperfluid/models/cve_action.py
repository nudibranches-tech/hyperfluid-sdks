# this file is @generated
import typing as t

from ..serialization import StrEnum


class CveAction(StrEnum):
    """What a matching rule does, from the mildest to the most disruptive."""

    ALERT = "alert"
    BLOCK_DEPLOY = "block_deploy"
    CUT_EGRESS = "cut_egress"
    CUT_INGRESS = "cut_ingress"
    ISOLATE = "isolate"
    STOP = "stop"


CveActionLiteral: t.TypeAlias = t.Literal[
    "alert", "block_deploy", "cut_egress", "cut_ingress", "isolate", "stop"
]
"""The values of :class:`CveAction`, which arguments take as plain strings too."""
