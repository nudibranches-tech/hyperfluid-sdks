// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// Whether the agent should be running. Stopping and starting is user-driven,
/// exactly like a container app: there is no autoscaler and no wake-on-request,
/// so a stopped agent answers nothing until someone starts it.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<AiAgentDesiredStateDto>))]
public readonly partial record struct AiAgentDesiredStateDto(string Value) : IStringEnum<AiAgentDesiredStateDto>
{
    /// <summary><c>Running</c></summary>
    public static AiAgentDesiredStateDto Running { get; } = new("Running");

    /// <summary><c>Stopped</c></summary>
    public static AiAgentDesiredStateDto Stopped { get; } = new("Stopped");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "Running" or "Stopped";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>Running</c></summary>
        public const string Running = "Running";

        /// <summary><c>Stopped</c></summary>
        public const string Stopped = "Stopped";
    }

    static AiAgentDesiredStateDto IStringEnum<AiAgentDesiredStateDto>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator AiAgentDesiredStateDto(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
