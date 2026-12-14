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
/// One commit, with who wrote it and for whom.
/// </summary>
public sealed partial record CodeCommit
{
    /// <summary>
    /// Lines it added and removed; <c>None</c> when the forge does not count them.
    /// </summary>
    [JsonPropertyName("additions")]
    public int? Additions { get; init; }

    /// <summary>The <c>author_email</c> property.</summary>
    [JsonPropertyName("author_email")]
    public required string AuthorEmail { get; init; }

    /// <summary>
    /// Empty when the forge does not say.
    /// </summary>
    [JsonPropertyName("author_name")]
    public required string AuthorName { get; init; }

    /// <summary>The <c>authored_at</c> property.</summary>
    [JsonPropertyName("authored_at")]
    public DateTimeOffset? AuthoredAt { get; init; }

    /// <summary>
    /// The console wrote it for the person who is its author (a Spec edit, a merge of <c>main</c>).
    /// </summary>
    [JsonPropertyName("console_write")]
    public required bool ConsoleWrite { get; init; }

    /// <summary>The <c>deletions</c> property.</summary>
    [JsonPropertyName("deletions")]
    public int? Deletions { get; init; }

    /// <summary>The <c>message</c> property.</summary>
    [JsonPropertyName("message")]
    public required string Message { get; init; }

    /// <summary>
    /// The person a Builder run wrote it for, from its <c>On-Behalf-Of</c> trailer.
    /// </summary>
    [JsonPropertyName("on_behalf_of")]
    public string? OnBehalfOf { get; init; }

    /// <summary>
    /// The Builder run that wrote it, from its <c>Yggdrasil-Run</c> trailer.
    /// </summary>
    [JsonPropertyName("run_id")]
    public Guid? RunId { get; init; }

    /// <summary>The <c>sha</c> property.</summary>
    [JsonPropertyName("sha")]
    public required string Sha { get; init; }

    /// <summary>
    /// The first line of the message.
    /// </summary>
    [JsonPropertyName("subject")]
    public required string Subject { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(CodeCommit? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Additions, other.Additions)
        && global::Hyperfluid.Equality.Equal(AuthorEmail, other.AuthorEmail)
        && global::Hyperfluid.Equality.Equal(AuthorName, other.AuthorName)
        && global::Hyperfluid.Equality.Equal(AuthoredAt, other.AuthoredAt)
        && global::Hyperfluid.Equality.Equal(ConsoleWrite, other.ConsoleWrite)
        && global::Hyperfluid.Equality.Equal(Deletions, other.Deletions)
        && global::Hyperfluid.Equality.Equal(Message, other.Message)
        && global::Hyperfluid.Equality.Equal(OnBehalfOf, other.OnBehalfOf)
        && global::Hyperfluid.Equality.Equal(RunId, other.RunId)
        && global::Hyperfluid.Equality.Equal(Sha, other.Sha)
        && global::Hyperfluid.Equality.Equal(Subject, other.Subject)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Additions));
        hash.Add(global::Hyperfluid.Equality.Hash(AuthorEmail));
        hash.Add(global::Hyperfluid.Equality.Hash(AuthorName));
        hash.Add(global::Hyperfluid.Equality.Hash(AuthoredAt));
        hash.Add(global::Hyperfluid.Equality.Hash(ConsoleWrite));
        hash.Add(global::Hyperfluid.Equality.Hash(Deletions));
        hash.Add(global::Hyperfluid.Equality.Hash(Message));
        hash.Add(global::Hyperfluid.Equality.Hash(OnBehalfOf));
        hash.Add(global::Hyperfluid.Equality.Hash(RunId));
        hash.Add(global::Hyperfluid.Equality.Hash(Sha));
        hash.Add(global::Hyperfluid.Equality.Hash(Subject));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
