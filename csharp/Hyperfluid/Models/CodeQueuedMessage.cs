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
/// A message pending in the session's queue: waiting to be sent, or held by
/// the agent, which reads it at its next step.
/// </summary>
public sealed partial record CodeQueuedMessage
{
    /// <summary>The <c>agent</c> property.</summary>
    [JsonPropertyName("agent")]
    public string? Agent { get; init; }

    /// <summary>The <c>attachments</c> property.</summary>
    [JsonPropertyName("attachments")]
    public required IReadOnlyList<CodeQueuedAttachment> Attachments { get; init; }

    /// <summary>The <c>author</c> property.</summary>
    [JsonPropertyName("author")]
    public required CodeMessageAuthor Author { get; init; }

    /// <summary>
    /// "Send now" can join it to the running turn.
    /// </summary>
    [JsonPropertyName("can_steer")]
    public required bool CanSteer { get; init; }

    /// <summary>
    /// A slash command that runs with <c>content</c> as arguments.
    /// </summary>
    [JsonPropertyName("command")]
    public string? Command { get; init; }

    /// <summary>
    /// The text as it will be sent, line comments included.
    /// </summary>
    [JsonPropertyName("content")]
    public required string Content { get; init; }

    /// <summary>The <c>created_at</c> property.</summary>
    [JsonPropertyName("created_at")]
    public required DateTimeOffset CreatedAt { get; init; }

    /// <summary>The <c>effort</c> property.</summary>
    [JsonPropertyName("effort")]
    public string? Effort { get; init; }

    /// <summary>
    /// Refused or out of delivery attempts: it will not be sent, and can
    /// only be deleted.
    /// </summary>
    [JsonPropertyName("failed")]
    public required bool Failed { get; init; }

    /// <summary>The <c>id</c> property.</summary>
    [JsonPropertyName("id")]
    public required Guid Id { get; init; }

    /// <summary>The <c>last_error</c> property.</summary>
    [JsonPropertyName("last_error")]
    public string? LastError { get; init; }

    /// <summary>The <c>model</c> property.</summary>
    [JsonPropertyName("model")]
    public string? Model { get; init; }

    /// <summary>
    /// The agent holds it and reads it at its next step: it then moves to the
    /// transcript. It can no longer be edited, deleted or reordered.
    /// </summary>
    [JsonPropertyName("steered")]
    public required bool Steered { get; init; }

    /// <summary>The <c>wait</c> property.</summary>
    [JsonPropertyName("wait")]
    public CodeQueueWait? Wait { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(CodeQueuedMessage? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Agent, other.Agent)
        && global::Hyperfluid.Equality.Equal(Attachments, other.Attachments)
        && global::Hyperfluid.Equality.Equal(Author, other.Author)
        && global::Hyperfluid.Equality.Equal(CanSteer, other.CanSteer)
        && global::Hyperfluid.Equality.Equal(Command, other.Command)
        && global::Hyperfluid.Equality.Equal(Content, other.Content)
        && global::Hyperfluid.Equality.Equal(CreatedAt, other.CreatedAt)
        && global::Hyperfluid.Equality.Equal(Effort, other.Effort)
        && global::Hyperfluid.Equality.Equal(Failed, other.Failed)
        && global::Hyperfluid.Equality.Equal(Id, other.Id)
        && global::Hyperfluid.Equality.Equal(LastError, other.LastError)
        && global::Hyperfluid.Equality.Equal(Model, other.Model)
        && global::Hyperfluid.Equality.Equal(Steered, other.Steered)
        && global::Hyperfluid.Equality.Equal(Wait, other.Wait)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Agent));
        hash.Add(global::Hyperfluid.Equality.Hash(Attachments));
        hash.Add(global::Hyperfluid.Equality.Hash(Author));
        hash.Add(global::Hyperfluid.Equality.Hash(CanSteer));
        hash.Add(global::Hyperfluid.Equality.Hash(Command));
        hash.Add(global::Hyperfluid.Equality.Hash(Content));
        hash.Add(global::Hyperfluid.Equality.Hash(CreatedAt));
        hash.Add(global::Hyperfluid.Equality.Hash(Effort));
        hash.Add(global::Hyperfluid.Equality.Hash(Failed));
        hash.Add(global::Hyperfluid.Equality.Hash(Id));
        hash.Add(global::Hyperfluid.Equality.Hash(LastError));
        hash.Add(global::Hyperfluid.Equality.Hash(Model));
        hash.Add(global::Hyperfluid.Equality.Hash(Steered));
        hash.Add(global::Hyperfluid.Equality.Hash(Wait));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
