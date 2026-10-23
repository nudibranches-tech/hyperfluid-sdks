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
/// Source for a file mount, as accepted by the public API. Discriminated by
/// <c>type</c>. Maps to <c>FileMountSource</c> on the CRD side (which is flat with
/// optional per-variant fields, since the CRD schema generator can't yet
/// express tagged enums).
/// </summary>
/// <remarks>
/// Match on the nested variant records. <see cref="Unrecognized"/> holds variants added to the API
/// after this SDK version, as raw JSON.
/// </remarks>
[JsonConverter(typeof(FileMountSourceInputConverter))]
public abstract partial record FileMountSourceInput
{
    private FileMountSourceInput() { }

    /// <summary>The <c>type</c> tag of this variant.</summary>
    public abstract string Type { get; }

    /// <summary>The <c>Inline</c> variant.</summary>
    /// <param name="Value">The fields of the variant.</param>
    public sealed record Inline(FileMountSourceInputInlineVariant Value) : FileMountSourceInput
    {
        /// <inheritdoc/>
        public override string Type => "Inline";
    }

    /// <summary>Wraps <paramref name="value"/> in <see cref="Inline"/>.</summary>
    /// <param name="value">The fields of the variant.</param>
    public static implicit operator FileMountSourceInput(FileMountSourceInputInlineVariant value) => new Inline(value);

    /// <summary>The <c>SecretManager</c> variant.</summary>
    /// <param name="Value">The fields of the variant.</param>
    public sealed record SecretManager(FileMountSourceInputSecretManagerVariant Value) : FileMountSourceInput
    {
        /// <inheritdoc/>
        public override string Type => "SecretManager";
    }

    /// <summary>Wraps <paramref name="value"/> in <see cref="SecretManager"/>.</summary>
    /// <param name="value">The fields of the variant.</param>
    public static implicit operator FileMountSourceInput(FileMountSourceInputSecretManagerVariant value) =>
        new SecretManager(value);

    /// <summary>A variant unknown to this SDK version, kept as the raw JSON object.</summary>
    /// <param name="Tag">The <c>type</c> of the variant.</param>
    /// <param name="Raw">The whole JSON object.</param>
    public sealed record Unrecognized(string Tag, JsonElement Raw) : FileMountSourceInput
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

internal sealed class FileMountSourceInputConverter : JsonConverter<FileMountSourceInput>
{
    public override FileMountSourceInput Read(
        ref Utf8JsonReader reader,
        Type typeToConvert,
        JsonSerializerOptions options
    )
    {
        using var document = JsonDocument.ParseValue(ref reader);
        var root = document.RootElement;
        return Json.Tag(root, "type") switch
        {
            "Inline" => new FileMountSourceInput.Inline(
                Json.Deserialize<FileMountSourceInputInlineVariant>(root, options)
            ),
            "SecretManager" => new FileMountSourceInput.SecretManager(
                Json.Deserialize<FileMountSourceInputSecretManagerVariant>(root, options)
            ),
            var tag => new FileMountSourceInput.Unrecognized(tag ?? string.Empty, root.Clone()),
        };
    }

    public override void Write(Utf8JsonWriter writer, FileMountSourceInput value, JsonSerializerOptions options)
    {
        if (value is FileMountSourceInput.Unrecognized unrecognized)
        {
            unrecognized.Raw.WriteTo(writer);
            return;
        }
        var fields = new List<KeyValuePair<string, JsonNode?>>();
        switch (value)
        {
            case FileMountSourceInput.Inline variant:
                fields.AddRange(Json.ToObject(variant.Value, options));
                break;
            case FileMountSourceInput.SecretManager variant:
                fields.AddRange(Json.ToObject(variant.Value, options));
                break;
        }
        Json.WriteTagged(writer, "type", value.Type, fields, options);
    }
}
