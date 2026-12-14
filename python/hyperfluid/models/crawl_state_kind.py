# this file is @generated
import typing as t

from ..serialization import StrEnum


class CrawlStateKind(StrEnum):
    """The values of `CrawlStateKind`; others are kept as received."""

    NOT_REQUESTED = "not_requested"
    REQUESTED = "requested"
    CAPTURED = "captured"
    FAILED = "failed"


CrawlStateKindLiteral: t.TypeAlias = t.Literal[
    "not_requested", "requested", "captured", "failed"
]
"""The values of :class:`CrawlStateKind`, which arguments take as plain strings too."""
