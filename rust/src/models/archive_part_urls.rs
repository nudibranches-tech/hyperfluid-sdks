// this file is @generated
use super::multipart_part_url::MultipartPartUrl;

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct ArchivePartUrls {
    /// Valid for 15 minutes, in the order asked.
    pub part_urls: Vec<MultipartPartUrl>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ArchivePartUrls {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(part_urls: Vec<MultipartPartUrl>) -> Self {
        Self {
            part_urls,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for ArchivePartUrls {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("part_urls")?;
        let rest = fields.rest()?;
        Ok(Self {
            part_urls: field_0,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for ArchivePartUrls {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("part_urls", &self.part_urls)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for ArchivePartUrls {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for ArchivePartUrls {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
