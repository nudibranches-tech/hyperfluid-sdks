// this file is @generated

/// An org admin's budget for one harbor (`harbor_storage_budgets.budget`),
/// inside the organization's limits. GiB values, `-1` = unlimited, absent =
/// the harbor shares the organization's limits at that level.
#[derive(Clone, Debug, Default, PartialEq)]
pub struct HarborStorageBudget {
    /// GiB per backend id.
    pub by_backend: Option<std::collections::HashMap<String, i64>>,

    /// GiB per product.
    pub by_product: Option<std::collections::HashMap<String, i64>>,

    /// GiB across every counted volume of the harbor.
    pub total_gb: Option<i64>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl HarborStorageBudget {
    /// Creates a value with every field unset.
    #[must_use]
    pub fn new() -> Self {
        Self {
            by_backend: None,
            by_product: None,
            total_gb: None,
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `by_backend`.
    #[must_use]
    pub fn by_backend(
        mut self,
        by_backend: impl Into<std::collections::HashMap<String, i64>>,
    ) -> Self {
        self.by_backend = Some(by_backend.into());
        self
    }

    /// Sets `by_product`.
    #[must_use]
    pub fn by_product(
        mut self,
        by_product: impl Into<std::collections::HashMap<String, i64>>,
    ) -> Self {
        self.by_product = Some(by_product.into());
        self
    }

    /// Sets `total_gb`.
    #[must_use]
    pub fn total_gb(mut self, total_gb: impl Into<i64>) -> Self {
        self.total_gb = Some(total_gb.into());
        self
    }
}

impl crate::models::codec::Decode for HarborStorageBudget {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("by_backend")?;
        let field_1 = fields.optional("by_product")?;
        let field_2 = fields.optional("total_gb")?;
        let rest = fields.rest()?;
        Ok(Self {
            by_backend: field_0,
            by_product: field_1,
            total_gb: field_2,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for HarborStorageBudget {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "by_backend", &self.by_backend)?;
        crate::models::codec::put_some(out, "by_product", &self.by_product)?;
        crate::models::codec::put_some(out, "total_gb", &self.total_gb)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for HarborStorageBudget {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for HarborStorageBudget {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
