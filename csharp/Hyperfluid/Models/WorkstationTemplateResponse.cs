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
/// A workstation template as returned by the API.
/// </summary>
public sealed partial record WorkstationTemplateResponse
{
    /// <summary>
    /// Base image the workstation pod will run on.
    /// </summary>
    [JsonPropertyName("baseImage")]
    public required string BaseImage { get; init; }

    /// <summary>The <c>description</c> property.</summary>
    [JsonPropertyName("description")]
    public string? Description { get; init; }

    /// <summary>The <c>displayName</c> property.</summary>
    [JsonPropertyName("displayName")]
    public required string DisplayName { get; init; }

    /// <summary>The <c>icon</c> property.</summary>
    [JsonPropertyName("icon")]
    public string? Icon { get; init; }

    /// <summary>
    /// Language facet badge.
    /// </summary>
    [JsonPropertyName("language")]
    public string? Language { get; init; }

    /// <summary>
    /// Kubernetes CRD name — the stable identifier for subsequent API calls.
    /// </summary>
    [JsonPropertyName("name")]
    public required string Name { get; init; }

    /// <summary>The <c>organizationId</c> property.</summary>
    [JsonPropertyName("organizationId")]
    public Guid? OrganizationId { get; init; }

    /// <summary>The <c>ownerUserId</c> property.</summary>
    [JsonPropertyName("ownerUserId")]
    public string? OwnerUserId { get; init; }

    /// <summary>The <c>scope</c> property.</summary>
    [JsonPropertyName("scope")]
    public required WorkstationTemplateScopeDto Scope { get; init; }

    /// <summary>
    /// The resolved setup script that the operator runs at provisioning.
    /// <c>null</c> when neither tooling nor an explicit script is declared.
    /// </summary>
    [JsonPropertyName("setupScript")]
    public string? SetupScript { get; init; }

    /// <summary>
    /// Declared tooling list.
    /// </summary>
    [JsonPropertyName("tooling")]
    public required IReadOnlyList<WorkstationToolDto> Tooling { get; init; }

    /// <summary>
    /// Semver string.
    /// </summary>
    [JsonPropertyName("version")]
    public required string Version { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(WorkstationTemplateResponse? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(BaseImage, other.BaseImage)
        && global::Hyperfluid.Equality.Equal(Description, other.Description)
        && global::Hyperfluid.Equality.Equal(DisplayName, other.DisplayName)
        && global::Hyperfluid.Equality.Equal(Icon, other.Icon)
        && global::Hyperfluid.Equality.Equal(Language, other.Language)
        && global::Hyperfluid.Equality.Equal(Name, other.Name)
        && global::Hyperfluid.Equality.Equal(OrganizationId, other.OrganizationId)
        && global::Hyperfluid.Equality.Equal(OwnerUserId, other.OwnerUserId)
        && global::Hyperfluid.Equality.Equal(Scope, other.Scope)
        && global::Hyperfluid.Equality.Equal(SetupScript, other.SetupScript)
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
        hash.Add(global::Hyperfluid.Equality.Hash(OwnerUserId));
        hash.Add(global::Hyperfluid.Equality.Hash(Scope));
        hash.Add(global::Hyperfluid.Equality.Hash(SetupScript));
        hash.Add(global::Hyperfluid.Equality.Hash(Tooling));
        hash.Add(global::Hyperfluid.Equality.Hash(Version));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
