# this file is @generated
from __future__ import annotations

import dataclasses

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class NextflowDefaultsResponse(BaseModel):
    """Platform defaults an absent environment/run field resolves to at reconcile
    (ADR-0050 §5) - read straight off `hf_lib_domain_nextflow`'s constants, so
    this is the single source of truth the frontend's placeholders follow
    instead of a hand-copied TypeScript duplicate that can drift."""

    head_cpu: str
    """Default head CPU (request and limit)."""

    head_memory: str
    """Default head memory (request and limit)."""

    max_buckets: int
    """Ceiling on `spec.buckets`."""

    max_config_bytes: int
    """Largest accepted environment `config` text, in bytes."""

    max_params_bytes: int
    """Largest accepted `params` document, in bytes."""

    max_run_name_len: int
    """Longest accepted run name."""

    nextflow_version: str
    """Nextflow release the platform runtime image is built on."""

    run_timeout_minutes: int
    """Default head wall-clock ceiling of a run, in minutes."""

    task_cpu: str
    """Default total CPU of the task namespace."""

    task_max_pods: int
    """Default `count/pods` ceiling of the task namespace."""

    task_memory: str
    """Default total memory of the task namespace."""

    work_volume_size: str
    """Default size of the shared work volume (a Kubernetes quantity)."""
