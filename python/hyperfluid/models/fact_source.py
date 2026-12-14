# this file is @generated
import typing as t

from ..serialization import StrEnum


class FactSource(StrEnum):
    """Where a fact was read."""

    SETTINGS = "settings"
    SPEC = "spec"
    DOCKERFILE = "dockerfile"
    MIGRATIONS = "migrations"
    TEMPLATE = "template"
    RELEASE = "release"
    PLATFORM = "platform"


FactSourceLiteral: t.TypeAlias = t.Literal[
    "settings", "spec", "dockerfile", "migrations", "template", "release", "platform"
]
"""The values of :class:`FactSource`, which arguments take as plain strings too."""
