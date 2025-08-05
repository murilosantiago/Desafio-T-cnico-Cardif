*** Settings ***
Library           RequestsLibrary
Resource          ../../resources/keywords/custom_keywords.robot

*** Variables ***
${BASE_URL}       https://reqres.in
${API_KEY}        reqres-free-v1
${HEADERS}        {"x-api-key": "${API_KEY}", "Content-Type": "application/json"}
${VERIFY}         False

*** Test Cases ***

Autenticacao Incorreta - Com Campos Vazios
    Create Session    reqres    ${BASE_URL}    headers=${HEADERS}    verify=${VERIFY}    disable_warnings=True
    ${payload}=    Create Dictionary    email=    password=
    ${response}=    POST On Session    reqres    /api/login    json=${payload}    expected_status=anything
    Log    ${response.text}
    ${json_response}=    Evaluate    json.loads('''${response.text}''')    json
    Run Keyword If    ${response.status_code} == 400
    ...    Should Be Equal    ${json_response['error']}    Missing email or username
    ...    ELSE IF    ${response.status_code} == 500
    ...    Should Contain    ${json_response['message']}    Something went wrong
    ...    ELSE
    ...    Fail    Status code ${response.status_code} not expected. Response: ${response.text}


Criação de Novo Usuário
    Create Session    reqres    ${BASE_URL}    headers=${HEADERS}    verify=${VERIFY}
    ${payload}=    Create Dictionary    name=Murilo    job=QA
    ${response}=    POST On Session   reqres    /api/users    json=${payload}
    Should Be Equal As Integers    ${response.status_code}    201
    Log Response    ${response.text}

Atualização de Usuário
    Create Session    reqres    ${BASE_URL}    headers=${HEADERS}    verify=${VERIFY}
    ${payload}=    Create Dictionary    name=Murilo Atualizado    job=QA Senior
    ${response}=    PUT On Session    reqres    /api/users/2    json=${payload}
    Should Be Equal As Integers    ${response.status_code}    200
    Log Response    ${response.text}

Busca de Usuário Único
    Create Session    reqres    ${BASE_URL}    headers=${HEADERS}    verify=${VERIFY}
    ${response}=    GET On Session    reqres    /api/users/2
    Should Be Equal As Integers    ${response.status_code}    200
    Log Response    ${response.text}

Exclusão de Usuário
    Create Session    reqres    ${BASE_URL}    headers=${HEADERS}    verify=${VERIFY}
    ${response}=    DELETE On Session    reqres    /api/users/2
    Should Be Equal As Integers    ${response.status_code}    204
    Log Response    ${response.status_code}
