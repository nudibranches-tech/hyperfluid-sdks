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
/// Full label definition supporting both static and dynamic types.
/// This is the primary type used for document classification labels.
///
/// Example YAML:
/// ```yaml
/// # Static label
/// - id: facture_eau
///   type: static
///   description: "Water utility invoices"
///
/// # Dynamic label with placeholders
/// - id: travaux
///   type: dynamic
///   description: "Construction work documents"
///   format: "TRAVAUX/{year}/{date}-{work_name}"
///   placeholders:
///     - id: year
///       source: "Extract the year from the document"
///       format: "YYYY"
///       rules: ["Must be 4 digits"]
/// ```
/// </summary>
/// <remarks>
/// Match on the nested variant records. <see cref="Unrecognized"/> holds variants added to the API
/// after this SDK version, as raw JSON.
/// </remarks>
[JsonConverter(typeof(LabelConverter))]
public abstract partial record Label
{
    private Label() { }

    /// <summary>The <c>type</c> tag of this variant.</summary>
    public abstract string Type { get; }

    /// <summary>
    /// Human-readable description for LLM classification
    /// </summary>
    [JsonPropertyName("description")]
    public required string Description { get; init; }

    /// <summary>
    /// Unique identifier for this label
    /// </summary>
    [JsonPropertyName("id")]
    public required string Id { get; init; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public virtual bool Equals(Label? other) =>
        other is not null
        && EqualityContract == other.EqualityContract
        && global::Hyperfluid.Equality.Equal(Description, other.Description)
        && global::Hyperfluid.Equality.Equal(Id, other.Id);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Description));
        hash.Add(global::Hyperfluid.Equality.Hash(Id));
        return hash.ToHashCode();
    }

    /// <summary>The <c>static</c> variant.</summary>
    /// <param name="Value">The fields of the variant.</param>
    public sealed record Static(LabelTypeStaticVariant Value) : Label
    {
        /// <inheritdoc/>
        public override string Type => "static";
    }

    /// <summary>The <c>dynamic</c> variant.</summary>
    /// <param name="Value">The fields of the variant.</param>
    public sealed record Dynamic(LabelTypeDynamicVariant Value) : Label
    {
        /// <inheritdoc/>
        public override string Type => "dynamic";
    }

    /// <summary>A variant unknown to this SDK version, kept as the raw JSON object.</summary>
    /// <param name="Tag">The <c>type</c> of the variant.</param>
    /// <param name="Raw">The whole JSON object.</param>
    public sealed record Unrecognized(string Tag, JsonElement Raw) : Label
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

internal sealed class LabelConverter : JsonConverter<Label>
{
    public override Label Read(ref Utf8JsonReader reader, Type typeToConvert, JsonSerializerOptions options)
    {
        using var document = JsonDocument.ParseValue(ref reader);
        var root = document.RootElement;
        return Json.Tag(root, "type") switch
        {
            "static" => new Label.Static(Json.Deserialize<LabelTypeStaticVariant>(root, options))
            {
                Description = Json.Deserialize<string>(Json.Property(root, "description"), options),
                Id = Json.Deserialize<string>(Json.Property(root, "id"), options),
            },
            "dynamic" => new Label.Dynamic(Json.Deserialize<LabelTypeDynamicVariant>(root, options))
            {
                Description = Json.Deserialize<string>(Json.Property(root, "description"), options),
                Id = Json.Deserialize<string>(Json.Property(root, "id"), options),
            },
            var tag => new Label.Unrecognized(tag ?? string.Empty, root.Clone())
            {
                Description = Json.Deserialize<string>(Json.Property(root, "description"), options),
                Id = Json.Deserialize<string>(Json.Property(root, "id"), options),
            },
        };
    }

    public override void Write(Utf8JsonWriter writer, Label value, JsonSerializerOptions options)
    {
        if (value is Label.Unrecognized unrecognized)
        {
            unrecognized.Raw.WriteTo(writer);
            return;
        }
        var fields = new List<KeyValuePair<string, JsonNode?>>();
        fields.Add(new("description", Json.ToNode(value.Description, options)));
        fields.Add(new("id", Json.ToNode(value.Id, options)));
        switch (value)
        {
            case Label.Static variant:
                fields.AddRange(Json.ToObject(variant.Value, options));
                break;
            case Label.Dynamic variant:
                fields.AddRange(Json.ToObject(variant.Value, options));
                break;
        }
        Json.WriteTagged(writer, "type", value.Type, fields, options);
    }
}
