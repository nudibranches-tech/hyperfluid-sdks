// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>The <c>UpdateCodeSessionRequest</c> object.</summary>
public sealed partial record UpdateCodeSessionRequest
{
    /// <summary>
    /// Repositories to add, validated as on create (10 in all at most, each
    /// with a credential serving its host). The sandbox clones them when it
    /// next starts, between turns; <c>repositories[].cloned</c> reports it.
    /// </summary>
    [JsonPropertyName("add_repositories")]
    public IReadOnlyList<CodeRepositoryInput>? AddRepositories { get; init; }

    /// <summary>The <c>permission_mode</c> property.</summary>
    [JsonPropertyName("permission_mode")]
    [JsonIgnore(Condition = JsonIgnoreCondition.WhenWritingDefault)]
    [JsonConverter(typeof(MaybeUnsetConverter<CodePermissionModeDto?>))]
    public MaybeUnset<CodePermissionModeDto?> PermissionMode { get; init; }

    /// <summary>
    /// <c>true</c> puts the sandbox to sleep, <c>false</c> wakes it.
    /// </summary>
    [JsonPropertyName("suspended")]
    [JsonIgnore(Condition = JsonIgnoreCondition.WhenWritingDefault)]
    [JsonConverter(typeof(MaybeUnsetConverter<bool?>))]
    public MaybeUnset<bool?> Suspended { get; init; }

    /// <summary>
    /// A rename: the title opencode generates never replaces it.
    /// </summary>
    [JsonPropertyName("title")]
    [JsonIgnore(Condition = JsonIgnoreCondition.WhenWritingDefault)]
    [JsonConverter(typeof(MaybeUnsetConverter<string?>))]
    public MaybeUnset<string?> Title { get; init; }

    /// <summary>The <c>visibility</c> property.</summary>
    [JsonPropertyName("visibility")]
    [JsonIgnore(Condition = JsonIgnoreCondition.WhenWritingDefault)]
    [JsonConverter(typeof(MaybeUnsetConverter<CodeVisibilityDto?>))]
    public MaybeUnset<CodeVisibilityDto?> Visibility { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(UpdateCodeSessionRequest? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(AddRepositories, other.AddRepositories)
        && global::Hyperfluid.Equality.Equal(PermissionMode, other.PermissionMode)
        && global::Hyperfluid.Equality.Equal(Suspended, other.Suspended)
        && global::Hyperfluid.Equality.Equal(Title, other.Title)
        && global::Hyperfluid.Equality.Equal(Visibility, other.Visibility)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(AddRepositories));
        hash.Add(global::Hyperfluid.Equality.Hash(PermissionMode));
        hash.Add(global::Hyperfluid.Equality.Hash(Suspended));
        hash.Add(global::Hyperfluid.Equality.Hash(Title));
        hash.Add(global::Hyperfluid.Equality.Hash(Visibility));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
