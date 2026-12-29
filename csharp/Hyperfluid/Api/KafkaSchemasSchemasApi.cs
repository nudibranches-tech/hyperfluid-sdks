// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Net.Http;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization.Metadata;
using System.Threading;
using System.Threading.Tasks;
using Hyperfluid.Models;

namespace Hyperfluid;

/// <summary>The <c>kafka_schemas.schemas</c> operations, as <see cref="IKafkaSchemasApi.Schemas"/> exposes them; mock it in tests.</summary>
public interface IKafkaSchemasSchemasApi
{
    /// <summary>The same operations, returning the status and headers of the response with its body.</summary>
    IKafkaSchemasSchemasApiWithRawResponse WithRawResponse { get; }

    /// <summary>The <c>subjects</c> operations.</summary>
    IKafkaSchemasSchemasSubjectsApi Subjects { get; }
}

/// <summary>The <c>kafka_schemas.schemas</c> operations, returning the status and headers of the response with its body.</summary>
public interface IKafkaSchemasSchemasApiWithRawResponse
{
    /// <summary>The <c>subjects</c> operations, returning the status and headers of the response with its body.</summary>
    IKafkaSchemasSchemasSubjectsApiWithRawResponse Subjects { get; }
}

/// <summary>The <c>kafka_schemas.schemas</c> operations. Get it from <see cref="KafkaSchemasApi.Schemas"/>.</summary>
public sealed partial class KafkaSchemasSchemasApi : IKafkaSchemasSchemasApi
{
    internal KafkaSchemasSchemasApi(ApiTransport transport)
    {
        WithRawResponse = new(transport);
        Subjects = new(transport);
    }

    /// <inheritdoc cref="IKafkaSchemasSchemasApi.WithRawResponse"/>
    public KafkaSchemasSchemasApiWithRawResponse WithRawResponse { get; }

    IKafkaSchemasSchemasApiWithRawResponse IKafkaSchemasSchemasApi.WithRawResponse => WithRawResponse;

    /// <inheritdoc cref="IKafkaSchemasSchemasApi.Subjects"/>
    public KafkaSchemasSchemasSubjectsApi Subjects { get; }

    IKafkaSchemasSchemasSubjectsApi IKafkaSchemasSchemasApi.Subjects => Subjects;
}

/// <summary>The <c>kafka_schemas.schemas</c> operations, returning the status and headers of the response with its body.</summary>
public sealed class KafkaSchemasSchemasApiWithRawResponse : IKafkaSchemasSchemasApiWithRawResponse
{
    private readonly ApiTransport _transport;

    internal KafkaSchemasSchemasApiWithRawResponse(ApiTransport transport)
    {
        _transport = transport;
        Subjects = new(transport);
    }

    /// <inheritdoc cref="IKafkaSchemasSchemasApiWithRawResponse.Subjects"/>
    public KafkaSchemasSchemasSubjectsApiWithRawResponse Subjects { get; }

    IKafkaSchemasSchemasSubjectsApiWithRawResponse IKafkaSchemasSchemasApiWithRawResponse.Subjects => Subjects;
}
