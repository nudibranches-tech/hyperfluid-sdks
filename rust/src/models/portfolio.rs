// this file is @generated
use super::{portfolio_app::PortfolioApp, portfolio_counts::PortfolioCounts};

/// What `GET portfolio` returns.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct Portfolio {
    /// Every app, by name.
    pub apps: Vec<PortfolioApp>,

    pub counts: PortfolioCounts,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl Portfolio {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(apps: Vec<PortfolioApp>, counts: PortfolioCounts) -> Self {
        Self {
            apps,
            counts,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for Portfolio {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("apps")?;
        let field_1 = fields.required("counts")?;
        let rest = fields.rest()?;
        Ok(Self {
            apps: field_0,
            counts: field_1,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for Portfolio {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("apps", &self.apps)?;
        out.put("counts", &self.counts)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for Portfolio {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for Portfolio {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
