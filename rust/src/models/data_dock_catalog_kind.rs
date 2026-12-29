// this file is @generated
use std::fmt;

use serde::{Deserialize, Deserializer, Serialize, Serializer};

/// Connector kind — the non-blocking management-UI-facing catalog variants.
#[derive(Clone, Debug, PartialEq, Eq, PartialOrd, Ord, Hash)]
#[non_exhaustive]
pub enum DataDockCatalogKind {
    Iceberg,
    Clickhouse,
    Mariadb,
    Mysql,
    Postgresql,
    Sqlserver,
    Singlestore,
    Opensearch,
    Cassandra,
    Bigquery,
    Redshift,
    Exasol,
    Druid,
    Elasticsearch,
    Mongodb,
    Tpch,
    Tpcds,
    Faker,
    /// A value this version of the SDK does not know yet.
    Unknown(String),
}

impl DataDockCatalogKind {
    /// The value as sent on the wire.
    #[must_use]
    pub fn as_str(&self) -> &str {
        match self {
            Self::Iceberg => "Iceberg",
            Self::Clickhouse => "Clickhouse",
            Self::Mariadb => "Mariadb",
            Self::Mysql => "Mysql",
            Self::Postgresql => "Postgresql",
            Self::Sqlserver => "Sqlserver",
            Self::Singlestore => "Singlestore",
            Self::Opensearch => "Opensearch",
            Self::Cassandra => "Cassandra",
            Self::Bigquery => "Bigquery",
            Self::Redshift => "Redshift",
            Self::Exasol => "Exasol",
            Self::Druid => "Druid",
            Self::Elasticsearch => "Elasticsearch",
            Self::Mongodb => "Mongodb",
            Self::Tpch => "Tpch",
            Self::Tpcds => "Tpcds",
            Self::Faker => "Faker",
            Self::Unknown(value) => value,
        }
    }
}

impl From<&str> for DataDockCatalogKind {
    fn from(value: &str) -> Self {
        match value {
            "Iceberg" => Self::Iceberg,
            "Clickhouse" => Self::Clickhouse,
            "Mariadb" => Self::Mariadb,
            "Mysql" => Self::Mysql,
            "Postgresql" => Self::Postgresql,
            "Sqlserver" => Self::Sqlserver,
            "Singlestore" => Self::Singlestore,
            "Opensearch" => Self::Opensearch,
            "Cassandra" => Self::Cassandra,
            "Bigquery" => Self::Bigquery,
            "Redshift" => Self::Redshift,
            "Exasol" => Self::Exasol,
            "Druid" => Self::Druid,
            "Elasticsearch" => Self::Elasticsearch,
            "Mongodb" => Self::Mongodb,
            "Tpch" => Self::Tpch,
            "Tpcds" => Self::Tpcds,
            "Faker" => Self::Faker,
            other => Self::Unknown(other.to_owned()),
        }
    }
}

impl From<String> for DataDockCatalogKind {
    fn from(value: String) -> Self {
        Self::from(value.as_str())
    }
}

impl std::str::FromStr for DataDockCatalogKind {
    type Err = std::convert::Infallible;

    fn from_str(value: &str) -> Result<Self, Self::Err> {
        Ok(Self::from(value))
    }
}

impl fmt::Display for DataDockCatalogKind {
    fn fmt(&self, f: &mut fmt::Formatter<'_>) -> fmt::Result {
        f.write_str(self.as_str())
    }
}

impl Serialize for DataDockCatalogKind {
    fn serialize<S: Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        serializer.serialize_str(self.as_str())
    }
}

impl<'de> Deserialize<'de> for DataDockCatalogKind {
    fn deserialize<D: Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        String::deserialize(deserializer).map(|value| Self::from(value.as_str()))
    }
}

impl crate::request::QueryParamValue for DataDockCatalogKind {
    fn encode(&self) -> String {
        self.to_string()
    }
}
