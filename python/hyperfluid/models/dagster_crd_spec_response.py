# this file is @generated
from __future__ import annotations

import dataclasses

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class DagsterCrdSpecResponse(BaseModel):
    """The live `Dagster` CRD spec (source of truth in K8s), including fields the DB
    does not cache (sleep_mode)."""

    sleep_mode: bool

    webserver_replicas: int

    code_location_image: str | None = None

    compute_log_bucket: str | None = None

    cpu_limit: str | None = None

    cpu_request: str | None = None

    memory_limit: str | None = None

    memory_request: str | None = None

    postgres_ref: str | None = None
