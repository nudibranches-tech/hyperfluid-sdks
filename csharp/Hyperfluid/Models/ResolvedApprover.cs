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
/// Who may give an approval, concretely.
/// </summary>
/// <remarks>
/// Match on the nested variant records. <see cref="Unrecognized"/> holds variants added to the API
/// after this SDK version, as raw JSON.
/// </remarks>
[JsonConverter(typeof(ResolvedApproverConverter))]
public abstract partial record ResolvedApprover
{
    private ResolvedApprover() { }

    /// <summary>The <c>type</c> tag of this variant.</summary>
    public abstract string Type { get; }

    /// <summary>The <c>team</c> variant.</summary>
    /// <param name="Value">The fields of the variant.</param>
    public sealed record Team(ResolvedApproverTeamVariant Value) : ResolvedApprover
    {
        /// <inheritdoc/>
        public override string Type => "team";
    }

    /// <summary>Wraps <paramref name="value"/> in <see cref="Team"/>.</summary>
    /// <param name="value">The fields of the variant.</param>
    public static implicit operator ResolvedApprover(ResolvedApproverTeamVariant value) => new Team(value);

    /// <summary>The <c>catalog_admins</c> variant.</summary>
    /// <param name="Value">The fields of the variant.</param>
    public sealed record CatalogAdmins(ResolvedApproverCatalogAdminsVariant Value) : ResolvedApprover
    {
        /// <inheritdoc/>
        public override string Type => "catalog_admins";
    }

    /// <summary>Wraps <paramref name="value"/> in <see cref="CatalogAdmins"/>.</summary>
    /// <param name="value">The fields of the variant.</param>
    public static implicit operator ResolvedApprover(ResolvedApproverCatalogAdminsVariant value) =>
        new CatalogAdmins(value);

    /// <summary>The <c>nobody</c> variant.</summary>
    /// <param name="Value">The fields of the variant.</param>
    public sealed record Nobody(ResolvedApproverNobodyVariant Value) : ResolvedApprover
    {
        /// <inheritdoc/>
        public override string Type => "nobody";
    }

    /// <summary>Wraps <paramref name="value"/> in <see cref="Nobody"/>.</summary>
    /// <param name="value">The fields of the variant.</param>
    public static implicit operator ResolvedApprover(ResolvedApproverNobodyVariant value) => new Nobody(value);

    /// <summary>A variant unknown to this SDK version, kept as the raw JSON object.</summary>
    /// <param name="Tag">The <c>type</c> of the variant.</param>
    /// <param name="Raw">The whole JSON object.</param>
    public sealed record Unrecognized(string Tag, JsonElement Raw) : ResolvedApprover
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

internal sealed class ResolvedApproverConverter : JsonConverter<ResolvedApprover>
{
    public override ResolvedApprover Read(ref Utf8JsonReader reader, Type typeToConvert, JsonSerializerOptions options)
    {
        using var document = JsonDocument.ParseValue(ref reader);
        var root = document.RootElement;
        return Json.Tag(root, "type") switch
        {
            "team" => new ResolvedApprover.Team(Json.Deserialize<ResolvedApproverTeamVariant>(root, options)),
            "catalog_admins" => new ResolvedApprover.CatalogAdmins(
                Json.Deserialize<ResolvedApproverCatalogAdminsVariant>(root, options)
            ),
            "nobody" => new ResolvedApprover.Nobody(Json.Deserialize<ResolvedApproverNobodyVariant>(root, options)),
            var tag => new ResolvedApprover.Unrecognized(tag ?? string.Empty, root.Clone()),
        };
    }

    public override void Write(Utf8JsonWriter writer, ResolvedApprover value, JsonSerializerOptions options)
    {
        if (value is ResolvedApprover.Unrecognized unrecognized)
        {
            unrecognized.Raw.WriteTo(writer);
            return;
        }
        var fields = new List<KeyValuePair<string, JsonNode?>>();
        switch (value)
        {
            case ResolvedApprover.Team variant:
                fields.AddRange(Json.ToObject(variant.Value, options));
                break;
            case ResolvedApprover.CatalogAdmins variant:
                fields.AddRange(Json.ToObject(variant.Value, options));
                break;
            case ResolvedApprover.Nobody variant:
                fields.AddRange(Json.ToObject(variant.Value, options));
                break;
        }
        Json.WriteTagged(writer, "type", value.Type, fields, options);
    }
}
