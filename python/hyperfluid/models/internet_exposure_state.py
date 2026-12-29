# this file is @generated
import typing as t

from ..serialization import StrEnum


class InternetExposureState(StrEnum):
    """Where a Data Dock's Trino stands between the exposure its spec asks for and
    the one the platform has actually enforced."""

    EXPOSED = "exposed"
    PRIVATE = "private"
    PUBLISHING = "publishing"
    REMOVING = "removing"


InternetExposureStateLiteral: t.TypeAlias = t.Literal[
    "exposed", "private", "publishing", "removing"
]
"""The values of :class:`InternetExposureState`, which arguments take as plain strings too."""
