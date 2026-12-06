// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// S3 destination for an inbound email pipeline.
/// </summary>
/// <remarks>
/// <para>
/// Two variants are accepted:
/// </para>
/// <para>
/// * **<c>DataContainer</c>** (legacy) — a <c>DataContainerBucket</c> UUID from Postgres.
/// </para>
/// <para>
/// * **<c>HarborBucket</c>** (ADR-0008) — an <c>HFBucket</c> CRD name under a Harbor UUID.
///   The bucket must exist and be Ready. No legacy fallback.
/// </para>
/// Match on the nested variant records. <see cref="Unrecognized"/> holds variants added to the API
/// after this SDK version, as raw JSON.
/// </remarks>
[JsonConverter(typeof(InboundEmailDestinationConfigConverter))]
public abstract partial record InboundEmailDestinationConfig
{
    private InboundEmailDestinationConfig() { }

    /// <summary>The <c>type</c> tag of this variant.</summary>
    public abstract string Type { get; }

    /// <summary>The <c>data_container</c> variant.</summary>
    /// <param name="Value">The fields of the variant.</param>
    public sealed record DataContainer(InboundEmailDestinationConfigDataContainerVariant Value)
        : InboundEmailDestinationConfig
    {
        /// <inheritdoc/>
        public override string Type => "data_container";
    }

    /// <summary>Wraps <paramref name="value"/> in <see cref="DataContainer"/>.</summary>
    /// <param name="value">The fields of the variant.</param>
    public static implicit operator InboundEmailDestinationConfig(
        InboundEmailDestinationConfigDataContainerVariant value
    ) => new DataContainer(value);

    /// <summary>The <c>harbor_bucket</c> variant.</summary>
    /// <param name="Value">The fields of the variant.</param>
    public sealed record HarborBucket(InboundEmailDestinationConfigHarborBucketVariant Value)
        : InboundEmailDestinationConfig
    {
        /// <inheritdoc/>
        public override string Type => "harbor_bucket";
    }

    /// <summary>Wraps <paramref name="value"/> in <see cref="HarborBucket"/>.</summary>
    /// <param name="value">The fields of the variant.</param>
    public static implicit operator InboundEmailDestinationConfig(
        InboundEmailDestinationConfigHarborBucketVariant value
    ) => new HarborBucket(value);

    /// <summary>The <c>external_s3</c> variant.</summary>
    /// <param name="Value">The fields of the variant.</param>
    public sealed record ExternalS3(InboundEmailDestinationConfigExternalS3Variant Value)
        : InboundEmailDestinationConfig
    {
        /// <inheritdoc/>
        public override string Type => "external_s3";
    }

    /// <summary>Wraps <paramref name="value"/> in <see cref="ExternalS3"/>.</summary>
    /// <param name="value">The fields of the variant.</param>
    public static implicit operator InboundEmailDestinationConfig(
        InboundEmailDestinationConfigExternalS3Variant value
    ) => new ExternalS3(value);

    /// <summary>A variant unknown to this SDK version, kept as the raw JSON object.</summary>
    /// <param name="Tag">The <c>type</c> of the variant.</param>
    /// <param name="Raw">The whole JSON object.</param>
    public sealed record Unrecognized(string Tag, JsonElement Raw) : InboundEmailDestinationConfig
    {
        /// <inheritdoc/>
        public override string Type => Tag;

        /// <inheritdoc/>
        public bool Equals(Unrecognized? other) =>
            other is not null
            && base.Equals(other)
            && Tag == other.Tag
            && global::Hyperfluid.Equality.Equal(Raw, other.Raw);

        /// <inheritdoc/>
        public override int GetHashCode() => HashCode.Combine(base.GetHashCode(), Tag);
    }
}

internal sealed class InboundEmailDestinationConfigConverter : JsonConverter<InboundEmailDestinationConfig>
{
    public override InboundEmailDestinationConfig Read(
        ref Utf8JsonReader reader,
        Type typeToConvert,
        JsonSerializerOptions options
    )
    {
        using var document = JsonDocument.ParseValue(ref reader);
        var root = document.RootElement;
        return Json.Tag(root, "type") switch
        {
            "data_container" => new InboundEmailDestinationConfig.DataContainer(
                Json.Deserialize<InboundEmailDestinationConfigDataContainerVariant>(root, options)
            ),
            "harbor_bucket" => new InboundEmailDestinationConfig.HarborBucket(
                Json.Deserialize<InboundEmailDestinationConfigHarborBucketVariant>(root, options)
            ),
            "external_s3" => new InboundEmailDestinationConfig.ExternalS3(
                Json.Deserialize<InboundEmailDestinationConfigExternalS3Variant>(root, options)
            ),
            var tag => new InboundEmailDestinationConfig.Unrecognized(tag ?? string.Empty, root.Clone()),
        };
    }

    public override void Write(
        Utf8JsonWriter writer,
        InboundEmailDestinationConfig value,
        JsonSerializerOptions options
    )
    {
        if (value is InboundEmailDestinationConfig.Unrecognized unrecognized)
        {
            unrecognized.Raw.WriteTo(writer);
            return;
        }
        var fields = new List<KeyValuePair<string, JsonNode?>>();
        switch (value)
        {
            case InboundEmailDestinationConfig.DataContainer variant:
                fields.AddRange(Json.ToObject(variant.Value, options));
                break;
            case InboundEmailDestinationConfig.HarborBucket variant:
                fields.AddRange(Json.ToObject(variant.Value, options));
                break;
            case InboundEmailDestinationConfig.ExternalS3 variant:
                fields.AddRange(Json.ToObject(variant.Value, options));
                break;
        }
        Json.WriteTagged(writer, "type", value.Type, fields, options);
    }
}
