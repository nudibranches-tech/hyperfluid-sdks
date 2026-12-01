# this file is @generated
import typing as t

from ..serialization import StrEnum


class EdgeClass(StrEnum):
    """The kind of traffic an edge carries, computed on the nodes the caller sees,
    so it never reveals what a hidden end is. Clients decode it tolerantly."""

    BETWEEN_APPS = "between_apps"
    PUBLIC_ENTRY = "public_entry"
    INTERNET_EGRESS = "internet_egress"
    PLATFORM = "platform"
    RESTRICTED = "restricted"


EdgeClassLiteral: t.TypeAlias = t.Literal[
    "between_apps", "public_entry", "internet_egress", "platform", "restricted"
]
"""The values of :class:`EdgeClass`, which arguments take as plain strings too."""
