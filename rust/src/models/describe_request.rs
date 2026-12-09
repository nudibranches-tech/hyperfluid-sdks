// this file is @generated
use super::describe_area::DescribeArea;

/// `POST …/products/{id}/describe`: which drift chip asked (it only filters the page).
#[derive(Clone, Debug, Default, PartialEq)]
pub struct DescribeRequest {
    pub area: Option<Option<DescribeArea>>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl DescribeRequest {
    /// Creates a value with every field unset.
    #[must_use]
    pub fn new() -> Self {
        Self {
            area: None,
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `area`.
    #[must_use]
    pub fn area(mut self, area: impl Into<DescribeArea>) -> Self {
        self.area = Some(Some(area.into()));
        self
    }

    /// Sends `area` as `null`, clearing it.
    #[must_use]
    pub fn clear_area(mut self) -> Self {
        self.area = Some(None);
        self
    }
}

impl crate::models::codec::Decode for DescribeRequest {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.nullable("area")?;
        let rest = fields.rest()?;
        Ok(Self {
            area: field_0,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for DescribeRequest {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "area", &self.area)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for DescribeRequest {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for DescribeRequest {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
