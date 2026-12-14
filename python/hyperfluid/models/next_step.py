# this file is @generated
import typing as t

from ..serialization import StrEnum


class NextStep(StrEnum):
    """The next step of a Change, in the order they are tried."""

    DESCRIBE = "describe"
    FIX_SPEC = "fix_spec"
    RESOLVE_CONFLICT = "resolve_conflict"
    PLAN = "plan"
    UPDATE_PLAN = "update_plan"
    BUILD = "build"
    WAIT_RUN = "wait_run"
    WAIT_BUILD = "wait_build"
    FIX_BUILD = "fix_build"
    WAIT_PREVIEW = "wait_preview"
    FIX_PREVIEW = "fix_preview"
    FIX_CHECKS = "fix_checks"
    SUBMIT = "submit"
    REVIEW = "review"
    APPLY = "apply"
    WAIT_APPLY = "wait_apply"
    RELEASE = "release"
    STAGE = "stage"
    SIGN_OFF = "sign_off"
    PROMOTE = "promote"
    DONE = "done"
    REVIEW_PROPOSALS = "review_proposals"
    WRITE_NEEDS = "write_needs"


NextStepLiteral: t.TypeAlias = t.Literal[
    "describe",
    "fix_spec",
    "resolve_conflict",
    "plan",
    "update_plan",
    "build",
    "wait_run",
    "wait_build",
    "fix_build",
    "wait_preview",
    "fix_preview",
    "fix_checks",
    "submit",
    "review",
    "apply",
    "wait_apply",
    "release",
    "stage",
    "sign_off",
    "promote",
    "done",
    "review_proposals",
    "write_needs",
]
"""The values of :class:`NextStep`, which arguments take as plain strings too."""
