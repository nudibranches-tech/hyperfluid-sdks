# this file is @generated
import typing as t

from ..serialization import StrEnum


class DataDockCatalogKind(StrEnum):
    """Connector kind — the non-blocking management-UI-facing catalog variants.

    A `Postgresql` catalog takes exactly one credential source:

    * `managed_postgresql_user_id` — a Hyperfluid-managed database. Only a
      synced, read-only (`viewer`) user may back it, the same contract the
      legacy `POST /data-containers/postgresql` endpoint enforces (see
      `resolve_viewer_backed_secret`).
    * `connection_secret_name` — a database Hyperfluid does not operate,
      reached with a credential bundle the user supplied.

    Every other bundle-configured connector takes `connection_secret_name`
    only. In every case the CR carries a secret *reference*; the operator
    resolves live credentials at reconcile time."""

    ICEBERG = "Iceberg"
    CLICKHOUSE = "Clickhouse"
    MARIADB = "Mariadb"
    MYSQL = "Mysql"
    POSTGRESQL = "Postgresql"
    TPCH = "Tpch"
    TPCDS = "Tpcds"
    FAKER = "Faker"


DataDockCatalogKindLiteral: t.TypeAlias = t.Literal[
    "Iceberg", "Clickhouse", "Mariadb", "Mysql", "Postgresql", "Tpch", "Tpcds", "Faker"
]
"""The values of :class:`DataDockCatalogKind`, which arguments take as plain strings too."""
