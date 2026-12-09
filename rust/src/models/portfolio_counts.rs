// this file is @generated

/// The chips above the table.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct PortfolioCounts {
    /// Apps with work in progress.
    pub changing: i32,

    /// Apps with a version in use.
    pub in_use: i32,

    /// Apps with a version waiting for the approvals the rules ask.
    pub waiting_approval: i32,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl PortfolioCounts {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(changing: i32, in_use: i32, waiting_approval: i32) -> Self {
        Self {
            changing,
            in_use,
            waiting_approval,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for PortfolioCounts {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("changing")?;
        let field_1 = fields.required("in_use")?;
        let field_2 = fields.required("waiting_approval")?;
        let rest = fields.rest()?;
        Ok(Self {
            changing: field_0,
            in_use: field_1,
            waiting_approval: field_2,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for PortfolioCounts {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("changing", &self.changing)?;
        out.put("in_use", &self.in_use)?;
        out.put("waiting_approval", &self.waiting_approval)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for PortfolioCounts {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for PortfolioCounts {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
