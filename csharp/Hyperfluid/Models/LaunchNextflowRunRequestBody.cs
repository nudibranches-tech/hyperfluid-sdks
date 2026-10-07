// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>The <c>LaunchNextflowRunRequestBody</c> object.</summary>
public sealed partial record LaunchNextflowRunRequestBody
{
    /// <summary>
    /// Delete intermediate work files when the run succeeds.
    /// </summary>
    [JsonPropertyName("cleanup")]
    public bool? Cleanup { get; init; }

    /// <summary>
    /// The run's name (also the <c>NextflowRun</c> CR name). When omitted, one is
    /// generated from the pipeline's repository slug plus a short random
    /// suffix.
    /// </summary>
    [JsonPropertyName("name")]
    public string? Name { get; init; }

    /// <summary>
    /// Pipeline parameters as a JSON object, passed with <c>-params-file</c>.
    /// </summary>
    [JsonPropertyName("params")]
    public string? Params { get; init; }

    /// <summary>
    /// A hosted-project shorthand (<c>nf-core/rnaseq</c>) or an <c>https://</c>
    /// repository URL.
    /// </summary>
    [JsonPropertyName("pipeline")]
    public required string Pipeline { get; init; }

    /// <summary>
    /// Config profiles (<c>-profile</c>).
    /// </summary>
    [JsonPropertyName("profiles")]
    public IReadOnlyList<string>? Profiles { get; init; }

    /// <summary>
    /// A finished run of the same environment to resume (<c>-resume</c>). Must
    /// name a run in a terminal phase with a session id.
    /// </summary>
    [JsonPropertyName("resume_from")]
    public string? ResumeFrom { get; init; }

    /// <summary>
    /// Branch, tag or commit (<c>-r</c>). Omitted runs the default branch.
    /// </summary>
    [JsonPropertyName("revision")]
    public string? Revision { get; init; }

    /// <summary>
    /// Wall-clock ceiling of the head, in minutes. Omitted resolves to the
    /// platform default.
    /// </summary>
    [JsonPropertyName("timeout_minutes")]
    public int? TimeoutMinutes { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(LaunchNextflowRunRequestBody? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Cleanup, other.Cleanup)
        && global::Hyperfluid.Equality.Equal(Name, other.Name)
        && global::Hyperfluid.Equality.Equal(Params, other.Params)
        && global::Hyperfluid.Equality.Equal(Pipeline, other.Pipeline)
        && global::Hyperfluid.Equality.Equal(Profiles, other.Profiles)
        && global::Hyperfluid.Equality.Equal(ResumeFrom, other.ResumeFrom)
        && global::Hyperfluid.Equality.Equal(Revision, other.Revision)
        && global::Hyperfluid.Equality.Equal(TimeoutMinutes, other.TimeoutMinutes)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Cleanup));
        hash.Add(global::Hyperfluid.Equality.Hash(Name));
        hash.Add(global::Hyperfluid.Equality.Hash(Params));
        hash.Add(global::Hyperfluid.Equality.Hash(Pipeline));
        hash.Add(global::Hyperfluid.Equality.Hash(Profiles));
        hash.Add(global::Hyperfluid.Equality.Hash(ResumeFrom));
        hash.Add(global::Hyperfluid.Equality.Hash(Revision));
        hash.Add(global::Hyperfluid.Equality.Hash(TimeoutMinutes));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
