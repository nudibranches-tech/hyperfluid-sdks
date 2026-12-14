# this file is @generated
import typing as t

from ..serialization import StrEnum


class ExampleEvidence(StrEnum):
    """An Example's state over all its evidence (tests and Staging checks) at a Spec version:
    Passing when the latest evidence passed and none failed, Failing when any failed, Not tested
    when nothing ran it."""

    PASSING = "passing"
    FAILING = "failing"
    NOT_TESTED = "not_tested"


ExampleEvidenceLiteral: t.TypeAlias = t.Literal["passing", "failing", "not_tested"]
"""The values of :class:`ExampleEvidence`, which arguments take as plain strings too."""
