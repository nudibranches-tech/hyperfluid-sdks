// this file is @generated
use std::fmt;

use serde::{Deserialize, Deserializer, Serialize, Serializer};

#[derive(Clone, Debug, PartialEq, Eq, PartialOrd, Ord, Hash)]
#[non_exhaustive]
pub enum PipelineType {
    Markitdown,
    HephaistosPdfeed,
    Labelizer,
    FileRouter,
    Copy,
    FileSorter,
    PageSplitter,
    Omnifeed,
    ContextEnricher,
    OpenData,
    GDriveConnector,
    InboundEmail,
    SharePointConnector,
    DecisionScan,
    /// A value this version of the SDK does not know yet.
    Unknown(String),
}

impl PipelineType {
    /// The value as sent on the wire.
    #[must_use]
    pub fn as_str(&self) -> &str {
        match self {
            Self::Markitdown => "Markitdown",
            Self::HephaistosPdfeed => "HephaistosPdfeed",
            Self::Labelizer => "Labelizer",
            Self::FileRouter => "FileRouter",
            Self::Copy => "Copy",
            Self::FileSorter => "FileSorter",
            Self::PageSplitter => "PageSplitter",
            Self::Omnifeed => "Omnifeed",
            Self::ContextEnricher => "ContextEnricher",
            Self::OpenData => "OpenData",
            Self::GDriveConnector => "GDriveConnector",
            Self::InboundEmail => "InboundEmail",
            Self::SharePointConnector => "SharePointConnector",
            Self::DecisionScan => "DecisionScan",
            Self::Unknown(value) => value,
        }
    }
}

impl From<&str> for PipelineType {
    fn from(value: &str) -> Self {
        match value {
            "Markitdown" => Self::Markitdown,
            "HephaistosPdfeed" => Self::HephaistosPdfeed,
            "Labelizer" => Self::Labelizer,
            "FileRouter" => Self::FileRouter,
            "Copy" => Self::Copy,
            "FileSorter" => Self::FileSorter,
            "PageSplitter" => Self::PageSplitter,
            "Omnifeed" => Self::Omnifeed,
            "ContextEnricher" => Self::ContextEnricher,
            "OpenData" => Self::OpenData,
            "GDriveConnector" => Self::GDriveConnector,
            "InboundEmail" => Self::InboundEmail,
            "SharePointConnector" => Self::SharePointConnector,
            "DecisionScan" => Self::DecisionScan,
            other => Self::Unknown(other.to_owned()),
        }
    }
}

impl From<String> for PipelineType {
    fn from(value: String) -> Self {
        Self::from(value.as_str())
    }
}

impl std::str::FromStr for PipelineType {
    type Err = std::convert::Infallible;

    fn from_str(value: &str) -> Result<Self, Self::Err> {
        Ok(Self::from(value))
    }
}

impl fmt::Display for PipelineType {
    fn fmt(&self, f: &mut fmt::Formatter<'_>) -> fmt::Result {
        f.write_str(self.as_str())
    }
}

impl Serialize for PipelineType {
    fn serialize<S: Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        serializer.serialize_str(self.as_str())
    }
}

impl<'de> Deserialize<'de> for PipelineType {
    fn deserialize<D: Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        String::deserialize(deserializer).map(|value| Self::from(value.as_str()))
    }
}

impl crate::request::QueryParamValue for PipelineType {
    fn encode(&self) -> String {
        self.to_string()
    }
}
