# this file is @generated
import typing as t

from ..serialization import StrEnum


class BuildStep(StrEnum):
    """The step a Build failed at: making the image ("Building app") or its tests ("Running tests")."""

    IMAGE = "image"
    TESTS = "tests"


BuildStepLiteral: t.TypeAlias = t.Literal["image", "tests"]
"""The values of :class:`BuildStep`, which arguments take as plain strings too."""
