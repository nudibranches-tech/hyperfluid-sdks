# this file is @generated
import typing as t

from ..serialization import StrEnum


class DataDockCatalogKind(StrEnum):
    """Connector kind — the non-blocking management-UI-facing catalog variants."""

    ICEBERG = "Iceberg"
    CLICKHOUSE = "Clickhouse"
    MARIADB = "Mariadb"
    MYSQL = "Mysql"
    POSTGRESQL = "Postgresql"
    SQLSERVER = "Sqlserver"
    SINGLESTORE = "Singlestore"
    OPENSEARCH = "Opensearch"
    CASSANDRA = "Cassandra"
    BIGQUERY = "Bigquery"
    REDSHIFT = "Redshift"
    EXASOL = "Exasol"
    DRUID = "Druid"
    ELASTICSEARCH = "Elasticsearch"
    MONGODB = "Mongodb"
    TPCH = "Tpch"
    TPCDS = "Tpcds"
    FAKER = "Faker"


DataDockCatalogKindLiteral: t.TypeAlias = t.Literal[
    "Iceberg",
    "Clickhouse",
    "Mariadb",
    "Mysql",
    "Postgresql",
    "Sqlserver",
    "Singlestore",
    "Opensearch",
    "Cassandra",
    "Bigquery",
    "Redshift",
    "Exasol",
    "Druid",
    "Elasticsearch",
    "Mongodb",
    "Tpch",
    "Tpcds",
    "Faker",
]
"""The values of :class:`DataDockCatalogKind`, which arguments take as plain strings too."""
