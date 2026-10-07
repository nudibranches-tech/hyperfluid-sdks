# this file is @generated
from __future__ import annotations

import dataclasses
from datetime import datetime

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class NextflowRunTaskResponse(BaseModel):
    """One task pod of a `NextflowRun` - a pod `nf-k8s` created for one process
    invocation, labelled with the run (ADR-0050 §3)."""

    name: str

    phase: str
    """Pod phase, or `Terminating` while a deletion is pending."""

    exit_code: int | None = None
    """Exit status of the task's container, once it has terminated."""

    finished_at: datetime | None = None

    message: str | None = None
    """Termination message, same fallback as `reason` (for `Unschedulable`,
    the scheduler's own message), capped at [`MAX_TASK_MESSAGE_BYTES`]."""

    node: str | None = None

    process: str | None = None
    """`nextflow.io/processName`, when the pod carries it."""

    reason: str | None = None
    """Brief termination reason (`OOMKilled`, `Error`, …) from the
    container's own terminated state, or - when the container never ran
    at all - from the pod's own status (`DeadlineExceeded`, `Evicted`).
    A Pending pod the scheduler cannot place reports `Unschedulable`."""

    started_at: datetime | None = None

    task_name: str | None = None
    """`nextflow.io/taskName`, when the pod carries it."""
