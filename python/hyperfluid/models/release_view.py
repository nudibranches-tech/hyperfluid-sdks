# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from uuid import UUID

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .carried_change import CarriedChange
    from .check_plan import CheckPlan
    from .commit_range import CommitRange
    from .generated_file import GeneratedFile
    from .pin_ledger_row import PinLedgerRow
    from .release_notes import ReleaseNotes
    from .release_summary import ReleaseSummary
    from .runtime import Runtime
    from .sign_off_view import SignOffView
    from .ygg_next_action import YggNextAction


@dataclasses.dataclass(kw_only=True)
class ReleaseView(BaseModel):
    """The `ReleaseView` object."""

    changes: list[CarriedChange]

    check_plans: list[CheckPlan]
    """The check the release carries for each of `examples`: written from the Example at release
    time, or why it could not be."""

    checks: list[GeneratedFile]

    contributors: list[UUID]
    """The person who made the release, and everyone who wrote a Change it carries."""

    digests: dict[str, str]

    examples: list[str]
    """The Examples of the Spec version the release is made of, by id: what its checks and its
    sign-off answer for."""

    next: YggNextAction

    pins: list[PinLedgerRow]
    """Every pin that put the release on an environment or took it off one, the oldest first."""

    release: ReleaseSummary

    unreviewed_commits: list[CommitRange]
    """Stretches of `main` no Change carried: listed at the Production pin, refused under
    Organisation (`unreviewed_commits`), recorded under Solo."""

    build_id: UUID | None = None

    error: str | None = None

    infra_hash: str | None = None
    """The hash of the Production infrastructure plan."""

    notes: ReleaseNotes | None = None

    runtime: Runtime | None = None

    runtimes: dict[str, Runtime] | None = None
    """One runtime per part."""

    sign_off: SignOffView | None = None
