# this file is @generated
import typing as t

from ..serialization import StrEnum


class OriginSource(StrEnum):
    """Where a proposal was read."""

    FILE = "file"
    TEMPLATE = "template"
    ACCESS = "access"
    CRAWL = "crawl"
    ASSISTANT = "assistant"


OriginSourceLiteral: t.TypeAlias = t.Literal[
    "file", "template", "access", "crawl", "assistant"
]
"""The values of :class:`OriginSource`, which arguments take as plain strings too."""
