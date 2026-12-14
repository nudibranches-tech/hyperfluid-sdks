// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// The AI that took a step for a person (UX revision 9.9 F4). The step stays the person's (D13.6):
/// this names which AI took it, so the activity reads "Builder · for Gaspard · pushed 3 files"
/// rather than the person's own click.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<EventAgent>))]
public readonly partial record struct EventAgent(string Value) : IStringEnum<EventAgent>
{
    /// <summary><c>builder</c></summary>
    public static EventAgent Builder { get; } = new("builder");

    /// <summary><c>assistant</c></summary>
    public static EventAgent Assistant { get; } = new("assistant");

    /// <summary><c>planner</c></summary>
    public static EventAgent Planner { get; } = new("planner");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "builder" or "assistant" or "planner";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>builder</c></summary>
        public const string Builder = "builder";

        /// <summary><c>assistant</c></summary>
        public const string Assistant = "assistant";

        /// <summary><c>planner</c></summary>
        public const string Planner = "planner";
    }

    static EventAgent IStringEnum<EventAgent>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator EventAgent(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
