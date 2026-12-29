# this file is @generated
import typing as t

from ..serialization import StrEnum


class TaggedKind(StrEnum):
    """A kind of resource that carries tags. `HFBucket` (S3 key/value tags in its
    spec) and app templates (catalog categories) are deliberately not here."""

    CONTAINER_APP = "container_app"
    MANAGED_POSTGRESQL = "managed_postgresql"
    KV_CACHE = "kv_cache"
    RABBITMQ = "rabbitmq"
    VIRTUAL_MACHINE = "virtual_machine"
    AIRFLOW = "airflow"
    NEXTFLOW = "nextflow"
    APP_INSTANCE = "app_instance"
    COMPUTE_DOCK = "compute_dock"
    BACKUP_TARGET = "backup_target"
    SAVED_QUERY = "saved_query"
    SECRET = "secret"
    MANAGED_POSTGRESQL_USER = "managed_postgresql_user"
    VIRTUAL_MACHINE_USER = "virtual_machine_user"


TaggedKindLiteral: t.TypeAlias = t.Literal[
    "container_app",
    "managed_postgresql",
    "kv_cache",
    "rabbitmq",
    "virtual_machine",
    "airflow",
    "nextflow",
    "app_instance",
    "compute_dock",
    "backup_target",
    "saved_query",
    "secret",
    "managed_postgresql_user",
    "virtual_machine_user",
]
"""The values of :class:`TaggedKind`, which arguments take as plain strings too."""
