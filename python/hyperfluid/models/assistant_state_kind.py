# this file is @generated
import typing as t

from ..serialization import StrEnum


class AssistantStateKind(StrEnum):
    """The values of `AssistantStateKind`; others are kept as received."""

    NOT_ASKED = "not_asked"
    WAITING_CRAWL = "waiting_crawl"
    READING = "reading"
    DONE = "done"
    FAILED = "failed"
    STOPPED = "stopped"


AssistantStateKindLiteral: t.TypeAlias = t.Literal[
    "not_asked", "waiting_crawl", "reading", "done", "failed", "stopped"
]
"""The values of :class:`AssistantStateKind`, which arguments take as plain strings too."""
