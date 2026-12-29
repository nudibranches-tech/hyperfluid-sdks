// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>The <c>CreateCodeSessionRequest</c> object.</summary>
public sealed partial record CreateCodeSessionRequest
{
    /// <summary>
    /// opencode agent (<c>build</c>, <c>plan</c>…).
    /// </summary>
    [JsonPropertyName("agent")]
    public string? Agent { get; init; }

    /// <summary>
    /// One of the model's <c>efforts</c>.
    /// </summary>
    [JsonPropertyName("effort")]
    public string? Effort { get; init; }

    /// <summary>The <c>handoff</c> property.</summary>
    [JsonPropertyName("handoff")]
    public CodeHandoffInput? Handoff { get; init; }

    /// <summary>
    /// <c>&lt;provider&gt;/&lt;model&gt;</c> from the models list.
    /// </summary>
    [JsonPropertyName("model")]
    public string? Model { get; init; }

    /// <summary>The <c>permission_mode</c> property.</summary>
    [JsonPropertyName("permission_mode")]
    public CodePermissionModeDto? PermissionMode { get; init; }

    /// <summary>
    /// Sandbox profile name; absent = the built-in Default.
    /// </summary>
    [JsonPropertyName("profile")]
    public string? Profile { get; init; }

    /// <summary>
    /// The first prompt; it also names the session and its working branch.
    /// Empty with <c>handoff</c>, which brings its own, or with <c>prompt_follows</c>.
    /// </summary>
    [JsonPropertyName("prompt")]
    public string? Prompt { get; init; }

    /// <summary>
    /// The first prompt carries files, which can only be uploaded to a session
    /// that exists: <c>prompt</c> still names the session, but is not queued or
    /// recorded here, and the caller sends it (with the files' references) to
    /// the new session once they are uploaded.
    /// </summary>
    [JsonPropertyName("prompt_follows")]
    public bool? PromptFollows { get; init; }

    /// <summary>
    /// At most 10, on any hosts; empty = a scratch sandbox with an empty
    /// workspace. The first is the primary one.
    /// </summary>
    [JsonPropertyName("repositories")]
    public IReadOnlyList<CodeRepositoryInput>? Repositories { get; init; }

    /// <summary>The <c>visibility</c> property.</summary>
    [JsonPropertyName("visibility")]
    public CodeVisibilityDto? Visibility { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(CreateCodeSessionRequest? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Agent, other.Agent)
        && global::Hyperfluid.Equality.Equal(Effort, other.Effort)
        && global::Hyperfluid.Equality.Equal(Handoff, other.Handoff)
        && global::Hyperfluid.Equality.Equal(Model, other.Model)
        && global::Hyperfluid.Equality.Equal(PermissionMode, other.PermissionMode)
        && global::Hyperfluid.Equality.Equal(Profile, other.Profile)
        && global::Hyperfluid.Equality.Equal(Prompt, other.Prompt)
        && global::Hyperfluid.Equality.Equal(PromptFollows, other.PromptFollows)
        && global::Hyperfluid.Equality.Equal(Repositories, other.Repositories)
        && global::Hyperfluid.Equality.Equal(Visibility, other.Visibility)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Agent));
        hash.Add(global::Hyperfluid.Equality.Hash(Effort));
        hash.Add(global::Hyperfluid.Equality.Hash(Handoff));
        hash.Add(global::Hyperfluid.Equality.Hash(Model));
        hash.Add(global::Hyperfluid.Equality.Hash(PermissionMode));
        hash.Add(global::Hyperfluid.Equality.Hash(Profile));
        hash.Add(global::Hyperfluid.Equality.Hash(Prompt));
        hash.Add(global::Hyperfluid.Equality.Hash(PromptFollows));
        hash.Add(global::Hyperfluid.Equality.Hash(Repositories));
        hash.Add(global::Hyperfluid.Equality.Hash(Visibility));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
