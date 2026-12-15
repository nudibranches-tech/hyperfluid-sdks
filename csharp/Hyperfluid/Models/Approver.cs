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
/// Who agrees when a rule fires.
/// </summary>
/// <remarks>
/// Match on the nested variant records. <see cref="Unrecognized"/> holds variants added to the API
/// after this SDK version, as raw JSON.
/// </remarks>
[JsonConverter(typeof(ApproverConverter))]
public abstract partial record Approver
{
    private Approver() { }

    /// <summary>The <c>type</c> tag of this variant.</summary>
    public abstract string Type { get; }

    /// <summary>The <c>group</c> variant.</summary>
    /// <param name="Value">The fields of the variant.</param>
    public sealed record Group(ApproverGroupVariant Value) : Approver
    {
        /// <inheritdoc/>
        public override string Type => "group";
    }

    /// <summary>Wraps <paramref name="value"/> in <see cref="Group"/>.</summary>
    /// <param name="value">The fields of the variant.</param>
    public static implicit operator Approver(ApproverGroupVariant value) => new Group(value);

    /// <summary>The <c>app_owner</c> variant.</summary>
    /// <param name="Value">The fields of the variant.</param>
    public sealed record AppOwner(ApproverAppOwnerVariant Value) : Approver
    {
        /// <inheritdoc/>
        public override string Type => "app_owner";
    }

    /// <summary>Wraps <paramref name="value"/> in <see cref="AppOwner"/>.</summary>
    /// <param name="value">The fields of the variant.</param>
    public static implicit operator Approver(ApproverAppOwnerVariant value) => new AppOwner(value);

    /// <summary>The <c>catalog_admins</c> variant.</summary>
    /// <param name="Value">The fields of the variant.</param>
    public sealed record CatalogAdmins(ApproverCatalogAdminsVariant Value) : Approver
    {
        /// <inheritdoc/>
        public override string Type => "catalog_admins";
    }

    /// <summary>Wraps <paramref name="value"/> in <see cref="CatalogAdmins"/>.</summary>
    /// <param name="value">The fields of the variant.</param>
    public static implicit operator Approver(ApproverCatalogAdminsVariant value) => new CatalogAdmins(value);

    /// <summary>A variant unknown to this SDK version, kept as the raw JSON object.</summary>
    /// <param name="Tag">The <c>type</c> of the variant.</param>
    /// <param name="Raw">The whole JSON object.</param>
    public sealed record Unrecognized(string Tag, JsonElement Raw) : Approver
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

internal sealed class ApproverConverter : JsonConverter<Approver>
{
    public override Approver Read(ref Utf8JsonReader reader, Type typeToConvert, JsonSerializerOptions options)
    {
        using var document = JsonDocument.ParseValue(ref reader);
        var root = document.RootElement;
        return Json.Tag(root, "type") switch
        {
            "group" => new Approver.Group(Json.Deserialize<ApproverGroupVariant>(root, options)),
            "app_owner" => new Approver.AppOwner(Json.Deserialize<ApproverAppOwnerVariant>(root, options)),
            "catalog_admins" => new Approver.CatalogAdmins(
                Json.Deserialize<ApproverCatalogAdminsVariant>(root, options)
            ),
            var tag => new Approver.Unrecognized(tag ?? string.Empty, root.Clone()),
        };
    }

    public override void Write(Utf8JsonWriter writer, Approver value, JsonSerializerOptions options)
    {
        if (value is Approver.Unrecognized unrecognized)
        {
            unrecognized.Raw.WriteTo(writer);
            return;
        }
        var fields = new List<KeyValuePair<string, JsonNode?>>();
        switch (value)
        {
            case Approver.Group variant:
                fields.AddRange(Json.ToObject(variant.Value, options));
                break;
            case Approver.AppOwner variant:
                fields.AddRange(Json.ToObject(variant.Value, options));
                break;
            case Approver.CatalogAdmins variant:
                fields.AddRange(Json.ToObject(variant.Value, options));
                break;
        }
        Json.WriteTagged(writer, "type", value.Type, fields, options);
    }
}
