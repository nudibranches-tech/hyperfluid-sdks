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
/// Request body for creating a workstation template.
/// </summary>
public sealed partial record CreateWorkstationTemplateRequest
{
    /// <summary>
    /// Fully-qualified base image reference. Must be on the vetted-base
    /// allow-list (<c>DEV_WORKSTATION_VETTED_BASE_IMAGES</c> env, plus the platform
    /// default the Helm chart derives from <c>global.registry</c>).
    /// </summary>
    [JsonPropertyName("baseImage")]
    public required string BaseImage { get; init; }

    /// <summary>The <c>description</c> property.</summary>
    [JsonPropertyName("description")]
    public string? Description { get; init; }

    /// <summary>
    /// Human-facing catalog name.
    /// </summary>
    [JsonPropertyName("displayName")]
    public required string DisplayName { get; init; }

    /// <summary>
    /// URL of the icon shown on the catalog card.
    /// </summary>
    [JsonPropertyName("icon")]
    public string? Icon { get; init; }

    /// <summary>
    /// Facet badge for catalog filtering (e.g. <c>"python"</c>, <c>"rust"</c>).
    /// </summary>
    [JsonPropertyName("language")]
    public string? Language { get; init; }

    /// <summary>
    /// Desired CRD name (ASCII, slugified by the server). When absent, the
    /// server generates a name from <c>displayName</c>.
    /// </summary>
    [JsonPropertyName("name")]
    public string? Name { get; init; }

    /// <summary>
    /// Organization the template is created in. Required for <c>org</c> and <c>user</c>
    /// scopes.
    /// </summary>
    [JsonPropertyName("organizationId")]
    public required Guid OrganizationId { get; init; }

    /// <summary>The <c>scope</c> property.</summary>
    [JsonPropertyName("scope")]
    public required WorkstationTemplateScopeDto Scope { get; init; }

    /// <summary>
    /// Raw, idempotent bash setup script. When non-empty, takes precedence over
    /// the <c>tooling</c>-generated script.
    /// </summary>
    [JsonPropertyName("script")]
    public string? Script { get; init; }

    /// <summary>
    /// High-level tool declarations. Resolved into a setup script by the server
    /// when <c>script</c> is absent or empty.
    /// </summary>
    [JsonPropertyName("tooling")]
    public IReadOnlyList<WorkstationToolDto>? Tooling { get; init; }

    /// <summary>
    /// Semver string (e.g. <c>"1.0.0"</c>).
    /// </summary>
    [JsonPropertyName("version")]
    public required string Version { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(CreateWorkstationTemplateRequest? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(BaseImage, other.BaseImage)
        && global::Hyperfluid.Equality.Equal(Description, other.Description)
        && global::Hyperfluid.Equality.Equal(DisplayName, other.DisplayName)
        && global::Hyperfluid.Equality.Equal(Icon, other.Icon)
        && global::Hyperfluid.Equality.Equal(Language, other.Language)
        && global::Hyperfluid.Equality.Equal(Name, other.Name)
        && global::Hyperfluid.Equality.Equal(OrganizationId, other.OrganizationId)
        && global::Hyperfluid.Equality.Equal(Scope, other.Scope)
        && global::Hyperfluid.Equality.Equal(Script, other.Script)
        && global::Hyperfluid.Equality.Equal(Tooling, other.Tooling)
        && global::Hyperfluid.Equality.Equal(Version, other.Version)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(BaseImage));
        hash.Add(global::Hyperfluid.Equality.Hash(Description));
        hash.Add(global::Hyperfluid.Equality.Hash(DisplayName));
        hash.Add(global::Hyperfluid.Equality.Hash(Icon));
        hash.Add(global::Hyperfluid.Equality.Hash(Language));
        hash.Add(global::Hyperfluid.Equality.Hash(Name));
        hash.Add(global::Hyperfluid.Equality.Hash(OrganizationId));
        hash.Add(global::Hyperfluid.Equality.Hash(Scope));
        hash.Add(global::Hyperfluid.Equality.Hash(Script));
        hash.Add(global::Hyperfluid.Equality.Hash(Tooling));
        hash.Add(global::Hyperfluid.Equality.Hash(Version));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
