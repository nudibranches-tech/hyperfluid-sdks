# this file is @generated
import typing as t

from ..serialization import StrEnum


class TemplateResourceKind(StrEnum):
    """What a template's resource is on the platform."""

    POSTGRES = "postgres"
    BUCKET = "bucket"


TemplateResourceKindLiteral: t.TypeAlias = t.Literal["postgres", "bucket"]
"""The values of :class:`TemplateResourceKind`, which arguments take as plain strings too."""
