# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from uuid import UUID

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .storage_limits import StorageLimits


@dataclasses.dataclass(kw_only=True)
class QuotaProfileResponse(BaseModel):
    """The `QuotaProfileResponse` object."""

    id: UUID

    is_default: bool
    """The plan organizations created without one are placed on."""

    max_api_calls_daily: int

    max_api_keys: int

    max_data_docks: int

    max_flink_deployments: int

    max_gpus: int
    """GPUs the org may hold at once, across every workload kind."""

    max_harbors: int

    max_kafka_clients: int

    max_kafka_gateway_ports: int

    max_kafka_replications: int

    max_kafka_services: int

    max_llm_rpm: int
    """Inference requests per minute allowed through the LLM gateway. `-1` = unlimited, in which case the platform's
    `InferencePolicy` defaults apply instead."""

    max_llm_tokens_monthly: int

    max_llm_tpm: int
    """Inference tokens per minute, same contract as `max_llm_rpm`."""

    max_model_servings: int

    max_nextflow_environments: int

    max_pipeline_runs_monthly: int

    max_pipelines: int

    max_ram_gb: int

    max_red_team_runs_monthly: int

    max_service_accounts: int

    max_storage_gb: int

    max_stream_connectors: int

    max_users: int

    max_vcpu: int

    max_virtual_machines: int

    name: str

    slug: str

    description: str | None = None

    llm_default_class: str | None = None
    """Service class given to an org a model's policy does not list
    (`reserved` | `high` | `standard` | `best_effort`)."""

    llm_offpeak_eligible: bool | None = None
    """Whether the org may use off-peak-only keys and earn the discount."""

    max_llm_tokens_per_slot: int | None = None
    """Counted tokens per 2h slot. `-1` = unlimited. Optional in the
    schema so a client generated from this spec still reads a console that
    predates the field."""

    storage_limits: StorageLimits | None = None
