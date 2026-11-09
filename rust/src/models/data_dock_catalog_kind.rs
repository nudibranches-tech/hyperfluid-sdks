// this file is @generated
use std::fmt;

use serde::{Deserialize, Deserializer, Serialize, Serializer};

/// Connector kind — the non-blocking management-UI-facing catalog variants.
///
/// A `Postgresql` catalog takes exactly one credential source:
///
/// * `managed_postgresql_user_id` — a Hyperfluid-managed database. Only a
///   synced, read-only (`viewer`) user may back it, the same contract the
///   legacy `POST /data-containers/postgresql` endpoint enforces (see
///   `resolve_viewer_backed_secret`).
/// * `connection_secret_name` — a database Hyperfluid does not operate,
///   reached with a credential bundle the user supplied.
///
/// Every other bundle-configured connector takes `connection_secret_name`
/// only. In every case the CR carries a secret *reference*; the operator
/// resolves live credentials at reconcile time.
#[derive(Clone, Debug, PartialEq, Eq, PartialOrd, Ord, Hash)]
#[non_exhaustive]
pub enum DataDockCatalogKind {
    Iceberg,
    Clickhouse,
    Mariadb,
    Mysql,
    Postgresql,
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
