# this file is @generated
import typing as t

from ..serialization import StrEnum


class ResourceKind(StrEnum):
    """Which monitoring target family a rule watches. One variant per
    `MonitoringTarget`, because that is what decides how `resource_ref` is
    resolved into a live target at evaluation time.

    ## `resource_ref` spellings
    Every kind but one stores a single identifier: a resource UUID, or — for
    [`ResourceKind::Model`] — the ISVC name (its namespace is derived from the
    org itself). [`ResourceKind::GithubRunnerPool`] is the exception and stores
    `"{harbor_id}/{pool_name}"`, because a CI Farm pool has no row and no id of
    its own: it is keyed by the harbor that owns it plus its `metadata.name`,
    and the pool name alone is not unique across an org's harbors."""

    POSTGRES = "postgres"
    MODEL = "model"
    CONTAINER_APP = "container_app"
    TRINO = "trino"
    KAFKA = "kafka"
    HF_KEY_VALUE_CACHE = "hf_key_value_cache"
    HF_RABBITMQ = "hf_rabbitmq"
    DEV_WORKSTATION = "dev_workstation"
    GITHUB_RUNNER_POOL = "github_runner_pool"
    SCHEDULED_QUERY = "scheduled_query"


ResourceKindLiteral: t.TypeAlias = t.Literal[
    "postgres",
    "model",
    "container_app",
    "trino",
    "kafka",
    "hf_key_value_cache",
    "hf_rabbitmq",
    "dev_workstation",
    "github_runner_pool",
    "scheduled_query",
]
"""The values of :class:`ResourceKind`, which arguments take as plain strings too."""
