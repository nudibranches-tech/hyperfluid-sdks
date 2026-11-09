// this file is @generated

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct BranchList {
    /// All local branches, current included.
    pub branches: Vec<String>,

    /// The currently checked-out branch.
    pub current: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl BranchList {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(branches: Vec<String>, current: impl Into<String>) -> Self {
        Self {
            branches,
            current: current.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for BranchList {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("branches")?;
        let field_1 = fields.required("current")?;
        let rest = fields.rest()?;
        Ok(Self {
            branches: field_0,
            current: field_1,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for BranchList {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("branches", &self.branches)?;
        out.put("current", &self.current)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for BranchList {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for BranchList {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
