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
/// Request body for updating an existing workstation template.
/// All fields are optional: absent fields leave the existing value unchanged.
/// </summary>
public sealed partial record UpdateWorkstationTemplateRequest
{
    /// <summary>The <c>baseImage</c> property.</summary>
    [JsonPropertyName("baseImage")]
    public string? BaseImage { get; init; }

    /// <summary>The <c>description</c> property.</summary>
    [JsonPropertyName("description")]
    public string? Description { get; init; }

    /// <summary>The <c>displayName</c> property.</summary>
    [JsonPropertyName("displayName")]
    public string? DisplayName { get; init; }

    /// <summary>The <c>icon</c> property.</summary>
    [JsonPropertyName("icon")]
    public string? Icon { get; init; }

    /// <summary>The <c>language</c> property.</summary>
    [JsonPropertyName("language")]
    public string? Language { get; init; }

    /// <summary>
    /// Send an empty string <c>""</c> to clear the explicit script and fall back to
    /// the tooling-generated one. Absent = do not change the script.
    /// </summary>
    [JsonPropertyName("script")]
    public string? Script { get; init; }

    /// <summary>
    /// Replaces the tooling list. When provided (with no <c>script</c>), triggers
    /// script regeneration from the new tooling.
    /// </summary>
    [JsonPropertyName("tooling")]
    public IReadOnlyList<WorkstationToolDto>? Tooling { get; init; }

    /// <summary>The <c>version</c> property.</summary>
    [JsonPropertyName("version")]
    public string? Version { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(UpdateWorkstationTemplateRequest? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(BaseImage, other.BaseImage)
        && global::Hyperfluid.Equality.Equal(Description, other.Description)
        && global::Hyperfluid.Equality.Equal(DisplayName, other.DisplayName)
        && global::Hyperfluid.Equality.Equal(Icon, other.Icon)
        && global::Hyperfluid.Equality.Equal(Language, other.Language)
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
        hash.Add(global::Hyperfluid.Equality.Hash(Script));
        hash.Add(global::Hyperfluid.Equality.Hash(Tooling));
        hash.Add(global::Hyperfluid.Equality.Hash(Version));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
