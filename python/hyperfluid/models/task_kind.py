# this file is @generated
import typing as t

from ..serialization import StrEnum


class TaskKind(StrEnum):
    """What a Task is for."""

    IMPLEMENT = "implement"
    UPDATE_CONSUMER = "update_consumer"
    MIGRATE = "migrate"
    INFRA = "infra"
    REVIEW = "review"


TaskKindLiteral: t.TypeAlias = t.Literal[
    "implement", "update_consumer", "migrate", "infra", "review"
]
"""The values of :class:`TaskKind`, which arguments take as plain strings too."""
