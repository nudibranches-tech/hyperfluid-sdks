# this file is @generated
import typing as t

from ..serialization import StrEnum


class ProgressStep(StrEnum):
    """One step of a long action, in the order the work takes them."""

    CHECKING = "checking"
    TEAM = "team"
    REPOSITORY = "repository"
    STARTING_FILES = "starting_files"
    FIRST_VERSION = "first_version"
    PLAN = "plan"
    BUILDER = "builder"


ProgressStepLiteral: t.TypeAlias = t.Literal[
    "checking",
    "team",
    "repository",
    "starting_files",
    "first_version",
    "plan",
    "builder",
]
"""The values of :class:`ProgressStep`, which arguments take as plain strings too."""
