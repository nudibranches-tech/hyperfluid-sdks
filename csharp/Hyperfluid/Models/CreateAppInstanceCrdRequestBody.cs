// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>The <c>CreateAppInstanceCrdRequestBody</c> object.</summary>
public sealed partial record CreateAppInstanceCrdRequestBody
{
    /// <summary>
    /// Custom domains to attach at install time, each to the template's public
    /// ContainerApp (a <c>ContainerApp</c> component declaring <c>network.host</c>) it
    /// names. Optional, at most 8.
    /// </summary>
    /// <remarks>
    /// An initial value: the operator adds them once, after which each app's
    /// Network tab owns its list. Each must be covered by a verified domain
    /// (Organization → Domains) and not be used by another app, exactly as on
    /// the Network tab.
    /// </remarks>
    [JsonPropertyName("custom_domains")]
    public IReadOnlyList<AppInstanceCustomDomain>? CustomDomains { get; init; }

    /// <summary>
    /// Concrete parameter values. Keys must match <c>AppTemplate.spec.parameters[*].name</c>.
    /// Validation against the declared parameter schema happens in the operator.
    /// </summary>
    [JsonPropertyName("parameters")]
    public JsonNode? Parameters { get; init; }

    /// <summary>
    /// DNS-1123 slug — also the CRD object name in the org namespace, and the
    /// initial display name (override later via <c>PATCH .../app-instances/{slug}</c>).
    /// </summary>
    [JsonPropertyName("slug")]
    public required string Slug { get; init; }

    /// <summary>
    /// Name of the <c>AppTemplate</c> to instantiate.
    /// </summary>
    [JsonPropertyName("template_name")]
    public required string TemplateName { get; init; }

    /// <summary>
    /// Semver version declared in <c>AppTemplate.spec.metadata.version</c>.
    /// </summary>
    [JsonPropertyName("template_version")]
    public required string TemplateVersion { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(CreateAppInstanceCrdRequestBody? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(CustomDomains, other.CustomDomains)
        && global::Hyperfluid.Equality.Equal(Parameters, other.Parameters)
        && global::Hyperfluid.Equality.Equal(Slug, other.Slug)
        && global::Hyperfluid.Equality.Equal(TemplateName, other.TemplateName)
        && global::Hyperfluid.Equality.Equal(TemplateVersion, other.TemplateVersion)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(CustomDomains));
        hash.Add(global::Hyperfluid.Equality.Hash(Parameters));
        hash.Add(global::Hyperfluid.Equality.Hash(Slug));
        hash.Add(global::Hyperfluid.Equality.Hash(TemplateName));
        hash.Add(global::Hyperfluid.Equality.Hash(TemplateVersion));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
