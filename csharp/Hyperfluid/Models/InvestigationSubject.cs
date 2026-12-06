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
/// Where the selected lines come from.
/// </summary>
/// <remarks>
/// Match on the nested variant records. <see cref="Unrecognized"/> holds variants added to the API
/// after this SDK version, as raw JSON.
/// </remarks>
[JsonConverter(typeof(InvestigationSubjectConverter))]
public abstract partial record InvestigationSubject
{
    private InvestigationSubject() { }

    /// <summary>The <c>kind</c> tag of this variant.</summary>
    public abstract string Kind { get; }

    /// <summary>The <c>container_app</c> variant.</summary>
    /// <param name="Value">The fields of the variant.</param>
    public sealed record ContainerApp(InvestigationSubjectContainerAppVariant Value) : InvestigationSubject
    {
        /// <inheritdoc/>
        public override string Kind => "container_app";
    }

    /// <summary>Wraps <paramref name="value"/> in <see cref="ContainerApp"/>.</summary>
    /// <param name="value">The fields of the variant.</param>
    public static implicit operator InvestigationSubject(InvestigationSubjectContainerAppVariant value) =>
        new ContainerApp(value);

    /// <summary>The <c>managed_postgresql</c> variant.</summary>
    /// <param name="Value">The fields of the variant.</param>
    public sealed record ManagedPostgresql(InvestigationSubjectManagedPostgresqlVariant Value) : InvestigationSubject
    {
        /// <inheritdoc/>
        public override string Kind => "managed_postgresql";
    }

    /// <summary>Wraps <paramref name="value"/> in <see cref="ManagedPostgresql"/>.</summary>
    /// <param name="value">The fields of the variant.</param>
    public static implicit operator InvestigationSubject(InvestigationSubjectManagedPostgresqlVariant value) =>
        new ManagedPostgresql(value);

    /// <summary>The <c>organization</c> variant.</summary>
    /// <param name="Value">The fields of the variant.</param>
    public sealed record Organization(InvestigationSubjectOrganizationVariant Value) : InvestigationSubject
    {
        /// <inheritdoc/>
        public override string Kind => "organization";
    }

    /// <summary>Wraps <paramref name="value"/> in <see cref="Organization"/>.</summary>
    /// <param name="value">The fields of the variant.</param>
    public static implicit operator InvestigationSubject(InvestigationSubjectOrganizationVariant value) =>
        new Organization(value);

    /// <summary>A variant unknown to this SDK version, kept as the raw JSON object.</summary>
    /// <param name="Tag">The <c>kind</c> of the variant.</param>
    /// <param name="Raw">The whole JSON object.</param>
    public sealed record Unrecognized(string Tag, JsonElement Raw) : InvestigationSubject
    {
        /// <inheritdoc/>
        public override string Kind => Tag;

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

internal sealed class InvestigationSubjectConverter : JsonConverter<InvestigationSubject>
{
    public override InvestigationSubject Read(
        ref Utf8JsonReader reader,
        Type typeToConvert,
        JsonSerializerOptions options
    )
    {
        using var document = JsonDocument.ParseValue(ref reader);
        var root = document.RootElement;
        return Json.Tag(root, "kind") switch
        {
            "container_app" => new InvestigationSubject.ContainerApp(
                Json.Deserialize<InvestigationSubjectContainerAppVariant>(root, options)
            ),
            "managed_postgresql" => new InvestigationSubject.ManagedPostgresql(
                Json.Deserialize<InvestigationSubjectManagedPostgresqlVariant>(root, options)
            ),
            "organization" => new InvestigationSubject.Organization(
                Json.Deserialize<InvestigationSubjectOrganizationVariant>(root, options)
            ),
            var tag => new InvestigationSubject.Unrecognized(tag ?? string.Empty, root.Clone()),
        };
    }

    public override void Write(Utf8JsonWriter writer, InvestigationSubject value, JsonSerializerOptions options)
    {
        if (value is InvestigationSubject.Unrecognized unrecognized)
        {
            unrecognized.Raw.WriteTo(writer);
            return;
        }
        var fields = new List<KeyValuePair<string, JsonNode?>>();
        switch (value)
        {
            case InvestigationSubject.ContainerApp variant:
                fields.AddRange(Json.ToObject(variant.Value, options));
                break;
            case InvestigationSubject.ManagedPostgresql variant:
                fields.AddRange(Json.ToObject(variant.Value, options));
                break;
            case InvestigationSubject.Organization variant:
                fields.AddRange(Json.ToObject(variant.Value, options));
                break;
        }
        Json.WriteTagged(writer, "kind", value.Kind, fields, options);
    }
}
