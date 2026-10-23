// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <remarks>
/// Match on the nested variant records. <see cref="Unrecognized"/> holds variants added to the API
/// after this SDK version, as raw JSON.
/// </remarks>
[JsonConverter(typeof(SecretValueConverter))]
public abstract partial record SecretValue
{
    private SecretValue() { }

    /// <summary>The <c>type</c> tag of this variant.</summary>
    public abstract string Type { get; }

    /// <summary>The <c>plaintext</c> variant.</summary>
    /// <param name="Value">The fields of the variant.</param>
    public sealed record Plaintext(SecretValuePlaintextVariant Value) : SecretValue
    {
        /// <inheritdoc/>
        public override string Type => "plaintext";
    }

    /// <summary>Wraps <paramref name="value"/> in <see cref="Plaintext"/>.</summary>
    /// <param name="value">The fields of the variant.</param>
    public static implicit operator SecretValue(SecretValuePlaintextVariant value) => new Plaintext(value);

    /// <summary>The <c>json</c> variant.</summary>
    /// <param name="Value">The fields of the variant.</param>
    public sealed record Json(SecretValueJsonVariant Value) : SecretValue
    {
        /// <inheritdoc/>
        public override string Type => "json";
    }

    /// <summary>Wraps <paramref name="value"/> in <see cref="Json"/>.</summary>
    /// <param name="value">The fields of the variant.</param>
    public static implicit operator SecretValue(SecretValueJsonVariant value) => new Json(value);

    /// <summary>The <c>oci_registry_config</c> variant.</summary>
    /// <param name="Value">The fields of the variant.</param>
    public sealed record OciRegistryConfig(SecretValueOciRegistryConfigVariant Value) : SecretValue
    {
        /// <inheritdoc/>
        public override string Type => "oci_registry_config";
    }

    /// <summary>Wraps <paramref name="value"/> in <see cref="OciRegistryConfig"/>.</summary>
    /// <param name="value">The fields of the variant.</param>
    public static implicit operator SecretValue(SecretValueOciRegistryConfigVariant value) =>
        new OciRegistryConfig(value);

    /// <summary>A variant unknown to this SDK version, kept as the raw JSON object.</summary>
    /// <param name="Tag">The <c>type</c> of the variant.</param>
    /// <param name="Raw">The whole JSON object.</param>
    public sealed record Unrecognized(string Tag, JsonElement Raw) : SecretValue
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

internal sealed class SecretValueConverter : JsonConverter<SecretValue>
{
    public override SecretValue Read(ref Utf8JsonReader reader, Type typeToConvert, JsonSerializerOptions options)
    {
        using var document = JsonDocument.ParseValue(ref reader);
        var root = document.RootElement;
        return Json.Tag(root, "type") switch
        {
            "plaintext" => new SecretValue.Plaintext(Json.Deserialize<SecretValuePlaintextVariant>(root, options)),
            "json" => new SecretValue.Json(Json.Deserialize<SecretValueJsonVariant>(root, options)),
            "oci_registry_config" => new SecretValue.OciRegistryConfig(
                Json.Deserialize<SecretValueOciRegistryConfigVariant>(root, options)
            ),
            var tag => new SecretValue.Unrecognized(tag ?? string.Empty, root.Clone()),
        };
    }

    public override void Write(Utf8JsonWriter writer, SecretValue value, JsonSerializerOptions options)
    {
        if (value is SecretValue.Unrecognized unrecognized)
        {
            unrecognized.Raw.WriteTo(writer);
            return;
        }
        var fields = new List<KeyValuePair<string, JsonNode?>>();
        switch (value)
        {
            case SecretValue.Plaintext variant:
                fields.AddRange(Json.ToObject(variant.Value, options));
                break;
            case SecretValue.Json variant:
                fields.AddRange(Json.ToObject(variant.Value, options));
                break;
            case SecretValue.OciRegistryConfig variant:
                fields.AddRange(Json.ToObject(variant.Value, options));
                break;
        }
        Json.WriteTagged(writer, "type", value.Type, fields, options);
    }
}
