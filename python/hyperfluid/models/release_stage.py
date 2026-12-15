# this file is @generated
import typing as t

from ..serialization import StrEnum


class ReleaseStage(StrEnum):
    """Where the release that carries an applied Change stands."""

    BUILDING = "building"
    BUILT = "built"
    ON_STAGING = "on_staging"
    SIGNED_OFF = "signed_off"
    IN_PRODUCTION = "in_production"
    REPLACED = "replaced"
    FAILED = "failed"
    SUPERSEDED = "superseded"


ReleaseStageLiteral: t.TypeAlias = t.Literal[
    "building",
    "built",
    "on_staging",
    "signed_off",
    "in_production",
    "replaced",
    "failed",
    "superseded",
]
"""The values of :class:`ReleaseStage`, which arguments take as plain strings too."""
